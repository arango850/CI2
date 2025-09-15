package com.icesiFisica.icesiFisica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.icesiFisica.icesiFisica.model.History;

public interface IHistoryRepository extends JpaRepository<History, Long> {

}
