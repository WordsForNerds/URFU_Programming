package ru.arkhipov.MySpringBoot2Dbase.service.discipline;


import ru.arkhipov.MySpringBoot2Dbase.entity.Discipline;

import java.util.List;


public interface DisciplineService {

    List<Discipline> getAllDisciplines();

    Discipline getDiscipline(int id);

    Discipline saveDiscipline(Discipline discipline);

    void deleteDiscipline(int id);

}