package br.com.app.api_andre.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.app.api_andre.model.domain.Corrida;

@Repository
public interface CorridaRepository extends JpaRepository<Corrida, Integer> {
	
	// CorridaRepository.java
	List<Corrida> findByNomeContainingIgnoreCase(String nome);

	
	// findByDisponivel do professor
	List<Corrida> findByFezParaTempo(boolean disponivel);
}
