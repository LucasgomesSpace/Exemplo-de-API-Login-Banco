package com.registrologin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.registrologin.entity.Login;
import com.registrologin.service.LoginService;

@RestController
@RequestMapping("/api/users")
public class LoginControler {

	@Autowired
	private LoginService loginService;

	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@RequestBody Login login) {
		if (login.getUsername() == null || login.getPassword() == null) {
			return ResponseEntity.badRequest().body("Username ou senha ausentes");
		}
		try {
			Login createdUser = loginService.createUser(login);
			return ResponseEntity.ok(createdUser);
		} catch (RuntimeException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@PostMapping("/login")
	public ResponseEntity<String> loginUser(@RequestBody Login login) {
		if (login.getUsername() == null || login.getPassword() == null) {
			return ResponseEntity.badRequest().body("Username ou senha ausentes");
		}
		return loginService.Fazerlogin(login.getUsername(), login.getPassword())
				.map(user -> ResponseEntity.ok("Login realisado com sucesso!"))
				.orElse(ResponseEntity.status(401).body("Usuário ou senha incorretos"));
	}
}