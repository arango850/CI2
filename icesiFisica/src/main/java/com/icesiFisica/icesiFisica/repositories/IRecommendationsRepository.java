package com.icesiFisica.icesiFisica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.icesiFisica.icesiFisica.model.Recommendations;

@Repository
public interface IRecommendationsRepository extends JpaRepository<Recommendations, Long> {

}
