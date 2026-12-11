package ru.arkhipov.MySpringBoot2Dbase.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ru.arkhipov.MySpringBoot2Dbase.entity.Discipline;
import ru.arkhipov.MySpringBoot2Dbase.service.discipline.DisciplineService;

import java.util.List;


@RestController
@RequestMapping("/api")
public class DisciplineController {

    @Autowired
    private DisciplineService disciplineService;


    @GetMapping("/disciplines")
    public ResponseEntity<List<Discipline>> getAllDisciplines() {

        return ResponseEntity.ok(disciplineService.getAllDisciplines());
    }

    @GetMapping("/disciplines/{id}")
    public ResponseEntity<Discipline> getDiscipline(@PathVariable("id") int id) {

        Discipline discipline = disciplineService.getDiscipline(id);

        if (discipline == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(discipline);
    }

    @PostMapping("/disciplines")
    public ResponseEntity<Discipline> saveDiscipline(@RequestBody Discipline discipline) {

        if (discipline.getId() != null) {
            return ResponseEntity.badRequest().build();
        }

        Discipline savedDiscipline = disciplineService.saveDiscipline(discipline);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedDiscipline);
    }

    @PutMapping("/disciplines")
    public ResponseEntity<Discipline> updateDiscipline(@RequestBody Discipline discipline) {

        if (discipline.getId() == null) {
            return ResponseEntity.badRequest().build();
        }

        if (disciplineService.getDiscipline(discipline.getId()) == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(disciplineService.saveDiscipline(discipline));
    }

    @DeleteMapping("/disciplines/{id}")
    public ResponseEntity<Void> deleteDiscipline(@PathVariable("id") int id) {

        if (disciplineService.getDiscipline(id) == null) {
            return ResponseEntity.notFound().build();
        }

        disciplineService.deleteDiscipline(id);

        return ResponseEntity.noContent().build();
    }

}