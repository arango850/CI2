package com.icesiFisica.icesiFisica.model;

import java.sql.Timestamp;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String lastName;
    private String email;

    private String password;

    private Timestamp createdAt;
    private boolean isActive;

    @ManyToOne
    @JoinColumn(name="role", nullable=false)
    private Role role;

    @OneToMany(mappedBy="user", fetch= FetchType.LAZY, cascade=CascadeType.ALL)
    private List<Report> reports;

    @OneToMany(mappedBy="user", fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Accesses> accesses;

    @OneToMany(mappedBy="user", fetch= FetchType.LAZY, cascade=CascadeType.ALL)
    private List<Trainer> trainers;

    @OneToMany(mappedBy="user", fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Notify> notifications;

    @OneToMany(mappedBy="user", fetch=FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Routines> routines;

    @OneToMany(mappedBy="user", fetch=FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Messages> messages;

    @OneToMany(mappedBy="user", fetch=FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Asignations> assignations;

    @OneToMany(mappedBy="user", fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<History> history;

    @OneToMany(mappedBy="user", fetch=FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Progress> progress;

    @OneToMany(mappedBy="user", fetch=FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Recommendations> recommendations;
    
}
