package com.icesiFisica.icesiFisica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.icesiFisica.icesiFisica.model.Notify;

@Repository
public interface INotifyRepository extends  JpaRepository<Notify, Long>{

}
