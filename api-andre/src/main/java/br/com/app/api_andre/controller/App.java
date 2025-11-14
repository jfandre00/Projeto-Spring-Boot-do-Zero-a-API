package br.com.app.api_andre.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class App {

	@GetMapping("/nome")
	public String obterMeuNome() {
		return "Andre Loureiro Montini Ferreira";
	}
	
	@GetMapping("/linguagem")
	public String obterMinhaLinguagem() {
		return "Java";
	}
	
	@GetMapping("/idade")
	public int obterMinhaIdade() {
		return 44;
	}
	
	@GetMapping("/salario")
	public double obterMeuSalario() {
		return 999;
	}
	
	@GetMapping("/professor")
	public boolean ehProfessor() {
		return false;
	}
}
