package ru.arkhipov.MySecondTestAppSpringBoot.service.bonus;


import ru.arkhipov.MySecondTestAppSpringBoot.model.Positions;
import ru.arkhipov.MySecondTestAppSpringBoot.service.bonus.AnnualBonusServiceImpl;

import org.springframework.stereotype.Service;
import java.time.Year;


@Service
public class AnnualBonusServiceImpl implements AnnualBonusService {

    @Override
    public double calculate(Positions positions, double salary, double bonus, int workDays) {

        int daysInYear = Year.now().length();

        return salary * bonus * daysInYear * positions.getPositionCoefficient() / workDays;
    }

    @Override
    public double calculateQuarterly(Positions positions, double salary, double bonus, int workDays) {

        if (!positions.isManager()) {
            return 0;
        }

        return calculate(positions, salary, bonus, workDays) / 4;
    }

}