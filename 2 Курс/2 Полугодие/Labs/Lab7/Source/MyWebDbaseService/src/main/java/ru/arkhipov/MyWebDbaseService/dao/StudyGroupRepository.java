package ru.arkhipov.MyWebDbaseService.dao;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ru.arkhipov.MyWebDbaseService.entity.StudyGroup;


@Repository
public interface StudyGroupRepository extends JpaRepository<StudyGroup, Integer> {

}