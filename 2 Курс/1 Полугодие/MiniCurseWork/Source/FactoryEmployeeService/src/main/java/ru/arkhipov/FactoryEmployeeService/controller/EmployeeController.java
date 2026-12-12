package ru.arkhipov.FactoryEmployeeService.controller;


import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.servlet.ModelAndView;

import org.springframework.security.core.Authentication;

import ru.arkhipov.FactoryEmployeeService.entity.Employee;
import ru.arkhipov.FactoryEmployeeService.repository.EmployeeRepository;

import ru.arkhipov.FactoryEmployeeService.service.UserActionService;
import ru.arkhipov.FactoryEmployeeService.service.RecordAccessService;


@Slf4j
@Controller
public class EmployeeController {

    private final EmployeeRepository employeeRepository;
    private final UserActionService userActionService;
    private final RecordAccessService recordAccessService;

    public EmployeeController(
            EmployeeRepository employeeRepository,
            UserActionService userActionService,
            RecordAccessService recordAccessService) {

        this.employeeRepository = employeeRepository;
        this.userActionService = userActionService;
        this.recordAccessService = recordAccessService;
    }

    @InitBinder("employee")
    public void initBinder(WebDataBinder binder) {

        binder.setAllowedFields("id", "name", "surname", "patronymic", "age", "salary");
    }

    @GetMapping("/list")
    public ModelAndView getAllEmployees(Authentication authentication) {

        ModelAndView mav = new ModelAndView("list-employees");

        mav.addObject("employees", recordAccessService.getEmployees(authentication));

        mav.addObject("isAdmin", recordAccessService.isAdmin(authentication));

        return mav;
    }

    @GetMapping("/addEmployeeForm")
    public ModelAndView addEmployeeForm(Authentication authentication) {

        ModelAndView mav = new ModelAndView("add-employee-form");

        mav.addObject("employee", new Employee());

        mav.addObject("specialties", recordAccessService.getSpecialties(authentication));

        return mav;
    }

    @PostMapping("/saveEmployee")
    public String saveEmployee(
            @ModelAttribute Employee employee,
            @RequestParam(name = "specialtyId", required = false) Long specialtyId,
            Authentication authentication) {

        boolean isNew = employee.getId() == null;

        Employee savedEmployee;

        if (isNew) {

            savedEmployee = new Employee();

            savedEmployee.setOwnerEmail(authentication.getName());
        } else {

            savedEmployee = recordAccessService.getEmployee(employee.getId(), authentication);
        }

        savedEmployee.setName(employee.getName());
        savedEmployee.setSurname(employee.getSurname());
        savedEmployee.setPatronymic(employee.getPatronymic());
        savedEmployee.setAge(employee.getAge());
        savedEmployee.setSalary(employee.getSalary());

        if (specialtyId != null) {

            savedEmployee.setSpecialty(recordAccessService.getSpecialty(specialtyId, authentication));
        } else {

            savedEmployee.setSpecialty(null);
        }

        savedEmployee = employeeRepository.save(savedEmployee);

        userActionService.record(
                authentication.getName(),
                isNew ? "CREATE" : "UPDATE",
                (isNew ? "Added" : "Updated") + " employee with ID: " + savedEmployee.getId()
        );

        return "redirect:/list";
    }

    @GetMapping("/showUpdateForm")
    public ModelAndView showUpdateForm(@RequestParam Long employeeId, Authentication authentication) {

        ModelAndView mav = new ModelAndView("add-employee-form");

        mav.addObject("employee", recordAccessService.getEmployee(employeeId, authentication));

        mav.addObject("specialties", recordAccessService.getSpecialties(authentication));

        return mav;
    }

    @PostMapping("/deleteEmployee")
    public String deleteEmployee(@RequestParam Long employeeId, Authentication authentication) {

        Employee employee = recordAccessService.getEmployee(employeeId, authentication);

        employeeRepository.delete(employee);

        userActionService.record(authentication.getName(), "DELETE", "Deleted employee with ID: " + employeeId);

        return "redirect:/list";
    }

}
