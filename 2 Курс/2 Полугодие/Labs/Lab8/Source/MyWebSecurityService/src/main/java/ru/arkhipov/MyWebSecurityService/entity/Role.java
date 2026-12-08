package ru.arkhipov.MyWebSecurityService.entity;


import jakarta.persistence.*;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;


import java.util.List;
import java.util.ArrayList;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;                     

    @ManyToMany(mappedBy = "roles")
    private List<User> users = new ArrayList<>();

}