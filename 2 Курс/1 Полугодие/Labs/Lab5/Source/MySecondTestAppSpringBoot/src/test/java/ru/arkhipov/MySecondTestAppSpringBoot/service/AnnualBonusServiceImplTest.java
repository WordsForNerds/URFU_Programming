package ru.arkhipov.MySecondTestAppSpringBoot.service;

import org.junit.jupiter.api.Test;
import ru.arkhipov.MySecondTestAppSpringBoot.model.Positions;
import ru.arkhipov.MySecondTestAppSpringBoot.service.bonus.AnnualBonusServiceImpl;

import java.time.Year;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class AnnualBonusServiceImplTest {

    @Test
    void calculate() {

        Positions position = Positions.HR;
        double salary = 100000.00;
        double bonus = 2.0;
        int workDays = 243;

        double result = new AnnualBonusServiceImpl()
                .calculate(position, salary, bonus, workDays);

        double expected = Year.now().isLeap()
                ? 361481.4814814815
                : 360493.8271604938;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void calculateQuarterlyForManager() {

        Positions position = Positions.TL;
        double salary = 100000.00;
        double bonus = 2.0;
        int workDays = 260;

        double result = new AnnualBonusServiceImpl()
                .calculateQuarterly(position, salary, bonus, workDays);

        // then
        double expected = Year.now().isLeap()
                ? 183000.0
                : 182500.0;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void calculateQuarterlyForNonManager() {

        Positions position = Positions.HR;
        double salary = 100000.00;
        double bonus = 2.0;
        int workDays = 260;

        double result = new AnnualBonusServiceImpl()
                .calculateQuarterly(position, salary, bonus, workDays);

        double expected = 0.0;

        assertThat(result).isEqualTo(expected);
    }
}