package com.icesiFisica.icesiFisica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.icesiFisica.icesiFisica.model.Progress;

@Repository
public interface IProgressRepository extends  JpaRepository<Progress, Long>{

}
