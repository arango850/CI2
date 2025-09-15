package com.icesiFisica.icesiFisica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.icesiFisica.icesiFisica.model.Messages;

@Repository
public interface IMessagesRepository extends JpaRepository<Messages, Long> {

}
