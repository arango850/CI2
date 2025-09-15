package com.icesiFisica.icesiFisica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.icesiFisica.icesiFisica.model.Exercise;

public interface IExerciseRepository extends JpaRepository<Exercise, Long> {

}
