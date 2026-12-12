package ru.arkhipov.FactoryEmployeeService.controller;


import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionInformation;
import org.springframework.security.core.userdetails.UserDetails;

import ru.arkhipov.FactoryEmployeeService.service.UserService;
import ru.arkhipov.FactoryEmployeeService.service.UserActionService;


@Controller
public class UserRoleController {

    private final UserService userService;
    private final UserActionService userActionService;
    private final SessionRegistry sessionRegistry;

    public UserRoleController(
            UserService userService,
            UserActionService userActionService,
            SessionRegistry sessionRegistry) {

        this.userService = userService;
        this.userActionService = userActionService;
        this.sessionRegistry = sessionRegistry;
    }

    @PostMapping("/users/change-role")
    public String changeRole(
            @RequestParam Long userId,
            @RequestParam String role,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        String email = userService.changeRole(userId, role, authentication.getName());

        for (Object principal : sessionRegistry.getAllPrincipals()) {

            if (principal instanceof UserDetails userDetails
                    && userDetails.getUsername().equals(email)) {

                for (SessionInformation session :
                        sessionRegistry.getAllSessions(principal, false)) {

                    session.expireNow();
                }
            }
        }

        userActionService.record(authentication.getName(), "CHANGE_ROLE", "Changed role of " + email + " to " + role);

        redirectAttributes.addFlashAttribute("success", "User role updated successfully.");

        return "redirect:/users";
    }

}
