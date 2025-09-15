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

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Exercise {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String name;
    
    @ManyToOne
    @JoinColumn(name="trainer_id", nullable= true)
    private Trainer trainer;

    private String type;

    private String description;

    private Integer length;

    private String trial;

    private String video_url;

    @OneToMany(mappedBy="exercise", fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Progress> progresses;

    @OneToMany(mappedBy="exercise", fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<RoutinesExercise> routinesExercises;
    
}
