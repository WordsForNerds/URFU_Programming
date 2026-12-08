package ru.arkhipov.MyWebSecurityService.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import ru.arkhipov.MyWebSecurityService.entity.User;


public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}