package ru.arkhipov.FactoryEmployeeService.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import ru.arkhipov.FactoryEmployeeService.entity.Role;


public interface RoleRepository extends JpaRepository<Role, Long> {

    Role findByName(String name);

}
