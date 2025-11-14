package br.com.app.api_andre.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.app.api_andre.model.domain.Corrida;
import br.com.app.api_andre.model.service.CorridaService;

@RestController
@RequestMapping("/api/corridas")
public class CorridaController {

	@Autowired
	private CorridaService corridaService;
	
	@GetMapping
	public ResponseEntity<List<Corrida>> obterLista() {
				
		List<Corrida> lista = corridaService.obterLista();
		
		if(lista.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		
		return ResponseEntity.ok(lista); 
	}
	
	
	@PostMapping
	public ResponseEntity<Corrida> incluir(@RequestBody Corrida corrida) {
		
		Corrida novaCorrida = corridaService.incluir(corrida);

		return ResponseEntity.status(HttpStatus.CREATED).body(novaCorrida);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Corrida> obterPorId(@PathVariable Integer id) {
		
		Corrida corrida = corridaService.obterPorId(id);
		
		return ResponseEntity.ok(corrida);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Corrida> alterar(@PathVariable Integer id, @RequestBody Corrida corridaAtualizada) {
		
		Corrida corrida = corridaService.alterar(id, corridaAtualizada);
		
		return ResponseEntity.ok(corrida);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Integer id) {
		corridaService.excluir(id);
		
		return ResponseEntity.noContent().build();		
	}
	
	@GetMapping("/nome")
	public ResponseEntity<List<Corrida>> obterPorNome(@RequestParam String nomeCorrida){
		
		List<Corrida> lista = corridaService.obterPorNome(nomeCorrida);
		
		if(lista.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		
		return ResponseEntity.ok(lista);
	}
	
	@GetMapping("/tempoSim")
	public ResponseEntity<List<Corrida>> obterFezParaTempoSim() {
		
		List<Corrida> lista = corridaService.obterFezParaTempoSim();
		
		if(lista.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		
		return ResponseEntity.ok(lista);
	}	
	
	@GetMapping("/tempoNao")
	public ResponseEntity<List<Corrida>> obterFezParaTempoNao() {
		
		List<Corrida> lista = corridaService.obterFezParaTempoNao();
		
		if(lista.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		
		return ResponseEntity.ok(lista);
	}	

}
