package ru.arkhipov.FactoryEmployeeService.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.security.core.Authentication;

import ru.arkhipov.FactoryEmployeeService.entity.Employee;

import ru.arkhipov.FactoryEmployeeService.service.CalculationService;
import ru.arkhipov.FactoryEmployeeService.service.RecordAccessService;

import java.math.BigDecimal;


@Controller
public class CalculationController {

    private final CalculationService calculationService;
    private final RecordAccessService recordAccessService;

    public CalculationController(CalculationService calculationService, RecordAccessService recordAccessService) {

        this.calculationService = calculationService;
        this.recordAccessService = recordAccessService;
    }

    @GetMapping("/calculation")
    public String calculation(
            @RequestParam(name = "employeeId", required = false) Long employeeId,
            @RequestParam(name = "bonusPercent", defaultValue = "10") BigDecimal bonusPercent,
            Model model,
            Authentication authentication) {

        model.addAttribute("employees", recordAccessService.getEmployees(authentication));

        model.addAttribute("employeeId", employeeId);
        model.addAttribute("bonusPercent", bonusPercent);

        if (employeeId == null) {

            return "calculation";
        }

        Employee employee = recordAccessService.getEmployee(employeeId, authentication);

        BigDecimal monthlySalary = employee.getSalary();

        model.addAttribute("monthlySalary", monthlySalary);

        if (bonusPercent.compareTo(BigDecimal.ZERO) < 0
                || bonusPercent.compareTo(BigDecimal.valueOf(100)) > 0) {

            model.addAttribute("error", "Bonus percentage must be between 0 and 100.");

            return "calculation";
        }

        BigDecimal annualSalary = calculationService.calculateAnnualSalary(monthlySalary);

        BigDecimal annualBonus = calculationService.calculateAnnualBonus(annualSalary, bonusPercent);

        BigDecimal totalIncome = calculationService.calculateTotalIncome(annualSalary, annualBonus);

        model.addAttribute("annualSalary", annualSalary);
        model.addAttribute("annualBonus", annualBonus);
        model.addAttribute("totalIncome", totalIncome);

        model.addAttribute("calculatedEmployee", employee.getName() + " " + employee.getSurname());

        return "calculation";
    }

}
