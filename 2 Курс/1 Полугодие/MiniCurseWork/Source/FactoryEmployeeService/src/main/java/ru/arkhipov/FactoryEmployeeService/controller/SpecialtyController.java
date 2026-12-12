package ru.arkhipov.FactoryEmployeeService.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.Authentication;

import ru.arkhipov.FactoryEmployeeService.entity.Specialty;

import ru.arkhipov.FactoryEmployeeService.repository.SpecialtyRepository;
import ru.arkhipov.FactoryEmployeeService.repository.EmployeeRepository;

import ru.arkhipov.FactoryEmployeeService.service.UserActionService;
import ru.arkhipov.FactoryEmployeeService.service.RecordAccessService;


@Controller
@RequestMapping("/specialties")
public class SpecialtyController {

    private final SpecialtyRepository specialtyRepository;
    private final EmployeeRepository employeeRepository;
    private final UserActionService userActionService;
    private final RecordAccessService recordAccessService;

    public SpecialtyController(
            SpecialtyRepository specialtyRepository,
            EmployeeRepository employeeRepository,
            UserActionService userActionService,
            RecordAccessService recordAccessService) {

        this.specialtyRepository = specialtyRepository;
        this.employeeRepository = employeeRepository;
        this.userActionService = userActionService;
        this.recordAccessService = recordAccessService;
    }

    @InitBinder("specialty")
    public void initBinder(WebDataBinder binder) {

        binder.setAllowedFields("id", "name", "description");
    }

    @GetMapping
    public String listSpecialties(Model model, Authentication authentication) {

        model.addAttribute("specialties", recordAccessService.getSpecialties(authentication));

        return "list-specialties";
    }

    @GetMapping("/add")
    public String addSpecialty(Model model) {

        model.addAttribute("specialty", new Specialty());

        return "add-specialty-form";
    }

    @PostMapping("/save")
    public String saveSpecialty(@ModelAttribute Specialty specialty, Authentication authentication) {

        boolean isNew = specialty.getId() == null;

        Specialty savedSpecialty;

        if (isNew) {

            savedSpecialty = new Specialty();

            savedSpecialty.setOwnerEmail(authentication.getName());
        } else {

            savedSpecialty = recordAccessService.getSpecialty(specialty.getId(), authentication);
        }

        savedSpecialty.setName(specialty.getName());
        savedSpecialty.setDescription(specialty.getDescription());

        savedSpecialty = specialtyRepository.save(savedSpecialty);

        userActionService.record(
                authentication.getName(),
                isNew ? "CREATE" : "UPDATE",
                (isNew ? "Added" : "Updated") + " specialty with ID: " + savedSpecialty.getId()
        );

        return "redirect:/specialties";
    }

    @GetMapping("/edit")
    public String editSpecialty(@RequestParam Long id, Model model, Authentication authentication) {

        Specialty specialty = recordAccessService.getSpecialty(id, authentication);

        model.addAttribute("specialty", specialty);

        return "add-specialty-form";
    }

    @PostMapping("/delete")
    public String deleteSpecialty(
            @RequestParam Long id,
            RedirectAttributes redirectAttributes,
            Authentication authentication) {

        Specialty specialty = recordAccessService.getSpecialty(id, authentication);

        if (employeeRepository.existsBySpecialty_Id(id)) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "Cannot delete this specialty because it is assigned to one or more employees."
            );

            return "redirect:/specialties";
        }

        try {

            specialtyRepository.delete(specialty);
        } catch (DataIntegrityViolationException e) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "Cannot delete this specialty because of related database records."
            );

            return "redirect:/specialties";
        }

        userActionService.record(authentication.getName(), "DELETE", "Deleted specialty with ID: " + id);

        return "redirect:/specialties";
    }

}
