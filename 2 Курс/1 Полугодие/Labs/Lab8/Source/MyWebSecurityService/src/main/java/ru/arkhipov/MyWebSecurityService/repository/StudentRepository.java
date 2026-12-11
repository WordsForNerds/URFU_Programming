package ru.arkhipov.MyWebSecurityService.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import ru.arkhipov.MyWebSecurityService.entity.Student;


public interface StudentRepository extends JpaRepository<Student, Long> {

}