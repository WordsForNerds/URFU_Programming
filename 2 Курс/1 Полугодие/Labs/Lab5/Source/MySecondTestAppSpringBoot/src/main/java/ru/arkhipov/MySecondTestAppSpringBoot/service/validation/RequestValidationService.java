package ru.arkhipov.MySecondTestAppSpringBoot.service.validation;


import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import ru.arkhipov.MySecondTestAppSpringBoot.exception.ValidationFailedException;


@Slf4j
@Service
public class RequestValidationService implements ValidationService {

    @Override
    public void isValid(BindingResult bindingResult)
            throws ValidationFailedException {

        if (bindingResult.hasErrors()) {

            for (FieldError error : bindingResult.getFieldErrors()) {

                log.error("Ошибка валидации поля {}: {}",
                        error.getField(),
                        error.getDefaultMessage());
            }

            throw new ValidationFailedException(
                    bindingResult.getFieldError().toString());
        }
    }
    
}