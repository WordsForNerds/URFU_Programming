package ru.arkhipov.MyWebDbaseService.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import ru.arkhipov.MyWebDbaseService.dao.StudyGroupRepository;
import ru.arkhipov.MyWebDbaseService.entity.StudyGroup;

import java.util.Optional;


@Controller
public class StudyGroupController {

    private final StudyGroupRepository studyGroupRepository;

    @Autowired
    public StudyGroupController(StudyGroupRepository studyGroupRepository) {

        this.studyGroupRepository = studyGroupRepository;
    }


    @GetMapping("/groups")
    public ModelAndView getAllStudyGroups() {

        ModelAndView mav = new ModelAndView("list-study-groups");

        mav.addObject("studyGroups", studyGroupRepository.findAll());

        return mav;
    }

    @GetMapping("/addStudyGroupForm")
    public ModelAndView addStudyGroupForm() {

        ModelAndView mav = new ModelAndView("add-study-group-form");

        StudyGroup studyGroup = new StudyGroup();
        mav.addObject("studyGroup", studyGroup);

        return mav;
    }

    @PostMapping("/saveStudyGroup")
    public RedirectView saveStudyGroup(@ModelAttribute StudyGroup studyGroup) {

        studyGroupRepository.save(studyGroup);

        return new RedirectView("/groups");
    }

    @GetMapping("/showStudyGroupUpdateForm")
    public ModelAndView showStudyGroupUpdateForm(@RequestParam Integer studyGroupId) {

        ModelAndView mav = new ModelAndView("add-study-group-form");

        Optional<StudyGroup> optionalStudyGroup = studyGroupRepository.findById(studyGroupId);
        StudyGroup studyGroup = new StudyGroup();

        if (optionalStudyGroup.isPresent()) {
            studyGroup = optionalStudyGroup.get();
        }

        mav.addObject("studyGroup", studyGroup);

        return mav;
    }

    @GetMapping("/deleteStudyGroup")
    public RedirectView deleteStudyGroup(@RequestParam Integer studyGroupId) {

        studyGroupRepository.deleteById(studyGroupId);

        return new RedirectView("/groups");
    }

}