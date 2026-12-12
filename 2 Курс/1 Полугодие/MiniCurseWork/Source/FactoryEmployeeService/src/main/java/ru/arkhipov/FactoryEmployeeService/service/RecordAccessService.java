package ru.arkhipov.FactoryEmployeeService.service;


import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import ru.arkhipov.FactoryEmployeeService.entity.Employee;
import ru.arkhipov.FactoryEmployeeService.entity.Specialty;

import ru.arkhipov.FactoryEmployeeService.repository.EmployeeRepository;
import ru.arkhipov.FactoryEmployeeService.repository.SpecialtyRepository;

import java.util.List;


@Service
public class RecordAccessService {

    private final EmployeeRepository employeeRepository;
    private final SpecialtyRepository specialtyRepository;

    public RecordAccessService(EmployeeRepository employeeRepository, SpecialtyRepository specialtyRepository) {

        this.employeeRepository = employeeRepository;
        this.specialtyRepository = specialtyRepository;
    }

    public boolean isAdmin(Authentication authentication) {

        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));
    }

    public boolean isReadOnly(Authentication authentication) {

        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_READ_ONLY"));
    }

    public boolean canViewAll(Authentication authentication) {

        return isAdmin(authentication) || isReadOnly(authentication);
    }

    public List<Employee> getEmployees(Authentication authentication) {

        if (canViewAll(authentication)) {

            return employeeRepository.findAll();
        }

        return employeeRepository.findAllByOwnerEmail(authentication.getName());
    }

    public List<Specialty> getSpecialties(Authentication authentication) {

        if (canViewAll(authentication)) {

            return specialtyRepository.findAll();
        }

        return specialtyRepository.findAllByOwnerEmail(authentication.getName());
    }

    public Employee getEmployee(Long id, Authentication authentication) {

        if (canViewAll(authentication)) {

            return employeeRepository.findById(id)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        }

        return employeeRepository.findByIdAndOwnerEmail(
                        id, authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Specialty getSpecialty(Long id, Authentication authentication) {

        if (canViewAll(authentication)) {

            return specialtyRepository.findById(id)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        }

        return specialtyRepository.findByIdAndOwnerEmail(
                        id, authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

}
