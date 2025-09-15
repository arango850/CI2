package com.icesiFisica.icesiFisica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.icesiFisica.icesiFisica.model.RoutinesExercise;
import com.icesiFisica.icesiFisica.model.RoutinesExercisePK;
@Repository
public interface IRoutinesExerciseRepository extends JpaRepository<RoutinesExercise, RoutinesExercisePK> {

}
