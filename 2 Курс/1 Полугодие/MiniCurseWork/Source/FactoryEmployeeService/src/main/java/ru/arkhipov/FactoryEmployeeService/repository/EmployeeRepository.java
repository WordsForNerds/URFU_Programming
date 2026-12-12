package ru.arkhipov.FactoryEmployeeService.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import ru.arkhipov.FactoryEmployeeService.entity.Employee;

import java.util.List;
import java.util.Optional;


public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsBySpecialty_Id(Long specialtyId);

    List<Employee> findAllByOwnerEmail(String ownerEmail);

    Optional<Employee> findByIdAndOwnerEmail(Long id, String ownerEmail);

}
