package ru.arkhipov.FactoryEmployeeService.controller;


import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.security.core.Authentication;

import ru.arkhipov.FactoryEmployeeService.entity.User;
import ru.arkhipov.FactoryEmployeeService.repository.UserRepository;
import ru.arkhipov.FactoryEmployeeService.service.RecordAccessService;

import java.util.Map;
import java.util.HashMap;


@ControllerAdvice(assignableTypes = {
        EmployeeController.class,
        SpecialtyController.class
})
public class OwnerInfoAdvice {

    private final UserRepository userRepository;
    private final RecordAccessService recordAccessService;

    public OwnerInfoAdvice(UserRepository userRepository, RecordAccessService recordAccessService) {

        this.userRepository = userRepository;
        this.recordAccessService = recordAccessService;
    }

    @ModelAttribute("ownerNames")
    public Map<String, String> ownerNames(Authentication authentication) {

        Map<String, String> names = new HashMap<>();

        if (authentication == null
                || !recordAccessService.isAdmin(authentication)) {

            return names;
        }

        for (User user : userRepository.findAll()) {

            names.put(user.getEmail(), user.getName());
        }

        return names;
    }

}
