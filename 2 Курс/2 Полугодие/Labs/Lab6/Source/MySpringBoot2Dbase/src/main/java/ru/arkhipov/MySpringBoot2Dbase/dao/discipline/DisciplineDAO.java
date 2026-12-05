package ru.arkhipov.MySpringBoot2Dbase.dao.discipline;


import ru.arkhipov.MySpringBoot2Dbase.entity.Discipline;

import java.util.List;


public interface DisciplineDAO {

    List<Discipline> getAllDisciplines();

    Discipline getDiscipline(int id);

    Discipline saveDiscipline(Discipline discipline);

    void deleteDiscipline(int id);

}