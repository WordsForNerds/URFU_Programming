package ru.arkhipov.FactoryEmployeeService.entity;


import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "SPECIALTIES")
public class Specialty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    @Column(name = "owner_email")
    private String ownerEmail;

}
