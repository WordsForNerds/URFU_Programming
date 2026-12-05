package ru.arkhipov.MySpringBoot2Dbase.dao.student;


import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ru.arkhipov.MySpringBoot2Dbase.entity.Student;

import java.util.List;


@Repository
public class StudentDAOImpl implements StudentDAO {

    @Autowired
    private EntityManager entityManager;


    @Override
    public List<Student> getAllStudents() {

        return entityManager.createQuery("from Student", Student.class).getResultList();
    }

    @Override
    public Student saveStudent(Student student) {

        return entityManager.merge(student);
    }

    @Override
    public Student getStudent(int id) {

        return entityManager.find(Student.class, id);
    }

    @Override
    public void deleteStudent(int id) {

        Query query = entityManager.createQuery("delete from Student where id = :studentId");

        query.setParameter("studentId", id);
        query.executeUpdate();
    }

}