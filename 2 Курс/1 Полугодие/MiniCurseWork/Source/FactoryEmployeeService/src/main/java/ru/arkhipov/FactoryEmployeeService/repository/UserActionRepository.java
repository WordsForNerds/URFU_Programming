package ru.arkhipov.FactoryEmployeeService.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import ru.arkhipov.FactoryEmployeeService.entity.UserAction;
import java.util.List;


public interface UserActionRepository extends JpaRepository<UserAction, Long> {

    List<UserAction> findAllByOrderByTimestampDesc();

}
