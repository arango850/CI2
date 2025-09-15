package com.icesiFisica.icesiFisica.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class RoutinesExercise {

    @EmbeddedId
    private RoutinesExercisePK id;

    @ManyToOne
    @MapsId("routineId")
    @JoinColumn(name="routine_id")
    private Routines routines;

    @ManyToOne
    @MapsId("exerciseId")
    @JoinColumn(name="exercise_id")
    private Exercise exercise;
}
