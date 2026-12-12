package ru.arkhipov.FactoryEmployeeService.service;


import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;


@Service
public class CalculationService {

    public BigDecimal calculateAnnualSalary(BigDecimal monthlySalary) {

        return monthlySalary.multiply(BigDecimal.valueOf(12))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateAnnualBonus(BigDecimal annualSalary, BigDecimal bonusPercent) {

        return annualSalary.multiply(bonusPercent)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateTotalIncome(BigDecimal annualSalary, BigDecimal annualBonus) {

        return annualSalary.add(annualBonus);
    }

}
