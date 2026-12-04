package ru.arkhipov.MyThirdTestAppSpringBoot.controller;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import ru.arkhipov.MyThirdTestAppSpringBoot.model.Request;
import ru.arkhipov.MyThirdTestAppSpringBoot.model.Response;
import ru.arkhipov.MyThirdTestAppSpringBoot.model.Codes;
import ru.arkhipov.MyThirdTestAppSpringBoot.model.ErrorCodes;
import ru.arkhipov.MyThirdTestAppSpringBoot.model.ErrorMessages;
import ru.arkhipov.MyThirdTestAppSpringBoot.service.response.ModifyResponseService;
import ru.arkhipov.MyThirdTestAppSpringBoot.service.validation.ValidationService;
import ru.arkhipov.MyThirdTestAppSpringBoot.util.DateTimeUtil;
import ru.arkhipov.MyThirdTestAppSpringBoot.exception.ValidationFailedException;
import ru.arkhipov.MyThirdTestAppSpringBoot.exception.UnsupportedCodeException;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;


@Slf4j
@RestController
public class MyController {

    private final ValidationService validationService;
    private final ModifyResponseService modifyResponseService;

    public MyController(
            ValidationService validationService,

            @Qualifier("ModifySystemTimeResponseService")
            ModifyResponseService modifyResponseService) {

        this.validationService = validationService;
        this.modifyResponseService = modifyResponseService;
    }

    @PostMapping(value = "/feedback")
    public ResponseEntity<Response> feedback(
            @Valid @RequestBody Request request,
            BindingResult bindingResult) {

        if (request.getStartTime() != null) {
            long endTime = System.currentTimeMillis();
            long elapsedTime = endTime - request.getStartTime();

            log.info("Время передачи запроса: {} мс", elapsedTime);
        }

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
                        "Не поддерживаемая ошибка");
            }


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
