package ru.arkhipov.MyWebSecurityService.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import ru.arkhipov.MyWebSecurityService.entity.Role;


public interface RoleRepository extends JpaRepository<Role, Long> {
                                                                    
    Role findByName(String name);

}