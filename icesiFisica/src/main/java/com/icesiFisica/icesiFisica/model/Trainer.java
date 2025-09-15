package com.icesiFisica.icesiFisica.model;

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

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Trainer {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="user_id", nullable= true)
    private User user;

    private boolean isCertified;

    private String specialty;

    private String description;

    @OneToMany(mappedBy="trainer", fetch=FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Routines> routines;

    @OneToMany(mappedBy="trainer", fetch=FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Messages> messages;

    @OneToMany(mappedBy="trainer", fetch=FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Exercise> exercises;

    @OneToMany(mappedBy="trainer", fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Events> events;

    @OneToMany(mappedBy="trainer", fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Asignations> assignations;

    @OneToMany(mappedBy="trainer", fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Recommendations> recommendations;

}
