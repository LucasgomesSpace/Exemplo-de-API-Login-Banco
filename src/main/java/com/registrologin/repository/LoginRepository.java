package com.registrologin.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.registrologin.entity.Login;



public interface LoginRepository extends JpaRepository<Login,Long> {

	Optional<Login> findByUsernameAndPassword(String username, String password);
	
	Optional<Login> findByUsername(String username);
}
