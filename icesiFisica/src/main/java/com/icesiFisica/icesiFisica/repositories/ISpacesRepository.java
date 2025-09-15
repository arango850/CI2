package com.icesiFisica.icesiFisica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.icesiFisica.icesiFisica.model.Spaces;

@Repository
public interface ISpacesRepository extends JpaRepository<Spaces, Long> {

}
