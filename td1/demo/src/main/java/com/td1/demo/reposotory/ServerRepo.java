package com.td1.demo.reposotory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.td1.demo.models.Server;

public interface ServerRepo  extends JpaRepository<Server, Long> {

}
