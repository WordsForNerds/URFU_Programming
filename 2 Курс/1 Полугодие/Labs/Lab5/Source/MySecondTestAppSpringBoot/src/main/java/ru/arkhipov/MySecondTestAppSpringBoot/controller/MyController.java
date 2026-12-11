package ru.arkhipov.MySecondTestAppSpringBoot.controller;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import ru.arkhipov.MySecondTestAppSpringBoot.model.Request;
import ru.arkhipov.MySecondTestAppSpringBoot.model.Response;
import ru.arkhipov.MySecondTestAppSpringBoot.model.Codes;
import ru.arkhipov.MySecondTestAppSpringBoot.model.ErrorCodes;
import ru.arkhipov.MySecondTestAppSpringBoot.model.ErrorMessages;

import ru.arkhipov.MySecondTestAppSpringBoot.service.bonus.AnnualBonusService;
import ru.arkhipov.MySecondTestAppSpringBoot.service.request.ModifyRequestService;
import ru.arkhipov.MySecondTestAppSpringBoot.service.response.ModifyResponseService;
import ru.arkhipov.MySecondTestAppSpringBoot.service.validation.ValidationService;

import ru.arkhipov.MySecondTestAppSpringBoot.util.DateTimeUtil;

import ru.arkhipov.MySecondTestAppSpringBoot.exception.ValidationFailedException;
import ru.arkhipov.MySecondTestAppSpringBoot.exception.UnsupportedCodeException;

import ru.arkhipov.MySecondTestAppSpringBoot.service.request.SendRequestService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;


@Slf4j
@RestController
public class MyController {

    private final ValidationService validationService;
    private final ModifyResponseService modifyResponseService;
    private final ModifyRequestService modifyRequestService;
    private final AnnualBonusService annualBonusService;
    private final SendRequestService sendRequestService;

    public MyController(
            ValidationService validationService,

            @Qualifier("ModifySystemTimeResponseService")
            ModifyResponseService modifyResponseService,

            @Qualifier("ModifySourceRequestService")
            ModifyRequestService modifyRequestService,

            AnnualBonusService annualBonusService,
            SendRequestService sendRequestService) {

        this.validationService = validationService;
        this.modifyResponseService = modifyResponseService;
        this.modifyRequestService = modifyRequestService;
        this.annualBonusService = annualBonusService;
        this.sendRequestService = sendRequestService;
    }

    @PostMapping(value = "/feedback")
    public ResponseEntity<Response> feedback(
            @Valid @RequestBody Request request,
            BindingResult bindingResult) {

        request.setStartTime(System.currentTimeMillis());

        log.info("Получен запрос: {}", request);

        Response response = Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(DateTimeUtil.getCustomFormat().format(new Date()))
                .code(Codes.SUCCESS)
                .errorCode(ErrorCodes.EMPTY)
                .errorMessage(ErrorMessages.EMPTY)
                .build();

        log.info("Создан первоначальный ответ: {}", response);


        try {
            validationService.isValid(bindingResult);

            log.info("Валидация запроса пройдена");

            if ("123".equals(request.getUid())) {

                log.error("Неподдерживаемое значение uid: {}",
                        request.getUid());

                throw new UnsupportedCodeException(
                        "Неподдерживаемая ошибка");
            }


            double annualBonus = annualBonusService.calculate(
                    request.getPosition(),
                    request.getSalary(),
                    request.getBonus(),
                    request.getWorkDays()
            );

            response.setAnnualBonus(annualBonus);

            modifyRequestService.modify(request);

            sendRequestService.send(request);

        } catch (ValidationFailedException e) {

            response.setCode(Codes.FAILED);
            response.setErrorCode(ErrorCodes.VALIDATION_EXCEPTION);
            response.setErrorMessage(ErrorMessages.VALIDATION);

            log.info("Ответ после ошибки валидации: {}", response);

            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);

        } catch (UnsupportedCodeException e) {

            response.setCode(Codes.FAILED);
            response.setErrorCode(ErrorCodes.UNSUPPORTED_EXCEPTION);
            response.setErrorMessage(ErrorMessages.UNSUPPORTED);

            log.info("Ответ после UnsupportedCodeException: {}", response);

            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);

        } catch (Exception e) {

            log.error("Произошла непредвиденная ошибка", e);

            response.setCode(Codes.FAILED);
            response.setErrorCode(ErrorCodes.UNKNOWN_EXCEPTION);
            response.setErrorMessage(ErrorMessages.UNKNOWN);

            log.info("Ответ после непредвиденной ошибки: {}", response);

            return new ResponseEntity<>(
                    response, HttpStatus.INTERNAL_SERVER_ERROR);
        }


        response = modifyResponseService.modify(response);

        log.info("Итоговый ответ: {}", response);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
}