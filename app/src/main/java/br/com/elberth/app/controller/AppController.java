package br.com.elberth.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app")
public class AppController {

	@GetMapping
	public String obterProjeto() {
		return "Projeto Spring Boot do Zero à API";
	}
}
