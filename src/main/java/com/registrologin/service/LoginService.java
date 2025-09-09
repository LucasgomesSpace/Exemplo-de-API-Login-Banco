package com.registrologin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.registrologin.entity.Login;
import com.registrologin.repository.LoginRepository;


@Service
public class LoginService {
	
	private final LoginRepository LoginRepository;
	public LoginService(LoginRepository loginRepository) {
		this.LoginRepository = loginRepository;
	}
	
	public List<Login> getAllUser(){
		return LoginRepository.findAll();
	}
	public Login getUserById(Long id) {
		return LoginRepository.findById(id).orElse(null);		
	}
	public Login createUser(Login login) {
		if(LoginRepository.findByUsername(login.getUsername()).isPresent()) {
			throw new RuntimeException("Username já existe");
	}
	return LoginRepository.save(login);
}
	public Optional<Login> Fazerlogin(String username, String password){
		return LoginRepository.findByUsernameAndPassword(username, password);
	}
	public void deleteUser(Long id) {
		LoginRepository.deleteById(id);
	}
}
