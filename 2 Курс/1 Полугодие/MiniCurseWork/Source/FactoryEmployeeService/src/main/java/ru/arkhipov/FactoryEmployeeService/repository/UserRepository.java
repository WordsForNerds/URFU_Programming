package ru.arkhipov.FactoryEmployeeService.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import ru.arkhipov.FactoryEmployeeService.entity.User;


public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}
