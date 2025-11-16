package com.td1.demo.reposotory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.td1.demo.models.Serveur;

public interface ServeurRepo  extends JpaRepository<Serveur, Long> {

}
