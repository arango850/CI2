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
public class Routines {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private boolean isPreDesigned;

    private Timestamp createdAt;

    private Timestamp dateLastChange;

    private boolean isActive;

    @ManyToOne
    @JoinColumn(name="user_id", nullable=false)
    private User user;

    @ManyToOne
    @JoinColumn(name="trainer_id", nullable=false)
    private Trainer trainer;

    @OneToMany(mappedBy="routine", fetch=FetchType.LAZY, cascade=CascadeType.ALL)
    private List<History> histories;

    @OneToMany(mappedBy="routine", fetch=FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Progress> progresses;

    @OneToMany(mappedBy="routine", fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Recommendations> recommendations;

    @OneToMany(mappedBy="routines", fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<RoutinesExercise> routinesExercises;

    


}
