package ru.arkhipov.FactoryEmployeeService.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import ru.arkhipov.FactoryEmployeeService.service.UserActionService;


@Controller
public class UserActionController {

    private final UserActionService userActionService;

    public UserActionController(UserActionService userActionService) {

        this.userActionService = userActionService;
    }

    @GetMapping("/logs")
    public String logs(Model model) {

        model.addAttribute("logs", userActionService.findAll());

        return "logs";
    }

}
