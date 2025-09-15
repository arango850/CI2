package com.icesiFisica.icesiFisica.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoutinesExercisePK {

    private Long routineId;

    private Long exerciseId;
}
