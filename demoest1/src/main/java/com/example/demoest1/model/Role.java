package com.example.demoest1.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //Genera getters y setters
@NoArgsConstructor// Genera constructor sin parámetros
@AllArgsConstructor// Genera constructor con parámetros
@Entity// Indica que esta clase es una entidad JPA
@Table(name="rol")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy="role", fetch= FetchType.LAZY, cascade= CascadeType.ALL) //Como se llama el atributo en la otra clase para relacionarlo, modificaciones en cascada para cada uno de los elementos, EAGER (Todas las relaciones existentes), lazy (nada de información relacionada)
    private List<User> users;

    


}
