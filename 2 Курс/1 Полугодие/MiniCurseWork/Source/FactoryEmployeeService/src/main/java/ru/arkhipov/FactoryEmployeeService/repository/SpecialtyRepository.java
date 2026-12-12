package ru.arkhipov.FactoryEmployeeService.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import ru.arkhipov.FactoryEmployeeService.entity.Specialty;

import java.util.List;
import java.util.Optional;


public interface SpecialtyRepository extends JpaRepository<Specialty, Long> {

    List<Specialty> findAllByOwnerEmail(String ownerEmail);

    Optional<Specialty> findByIdAndOwnerEmail(Long id, String ownerEmail);

}
