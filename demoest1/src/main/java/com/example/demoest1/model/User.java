package com.example.demoest1.model;

import java.sql.Timestamp;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data //Genera getters y setters
@NoArgsConstructor// Genera constructor sin parámetros
@AllArgsConstructor// Genera constructor con parámetros
@Entity// Indica que esta clase es una entidad JPA
@Table(name="users")// Indica que esta clase está mapeada a la tabla "users"
public class User {

    @Id// Indica que este campo es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)// Indica que el valor de este campo se generará automáticamente
    private Long id;
    @Column(unique=true, length=50)
    private String username;
    private String email;
    @Column(name = "password_hash")
    private String password_hash;
    private String bio;
    @Column(name = "created_at", nullable=false, updatable=false, insertable=false)
    private Timestamp createdAt;
     @ManyToOne
     @JoinColumn(name="role_id", nullable=false)
     private Role role;

     @OneToMany(mappedBy= "user",fetch= FetchType.LAZY, cascade= CascadeType.ALL)
     @ToString.Exclude
     @JsonIgnore
     private List<Game> games;

     @OneToMany(mappedBy="user",fetch= FetchType.LAZY, cascade= CascadeType.ALL)
     private List<Participants> participants;

     @OneToMany(mappedBy="user",fetch= FetchType.LAZY, cascade= CascadeType.ALL)
     private List<Comments> comments;

     @OneToMany(mappedBy="user",fetch= FetchType.LAZY, cascade= CascadeType.ALL)
     private List<Sessions> sessions;



}
