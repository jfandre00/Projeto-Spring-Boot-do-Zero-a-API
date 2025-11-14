package br.com.app.api_andre.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.com.app.api_andre.model.domain.Corrida;
import br.com.app.api_andre.model.repository.CorridaRepository;

@Service
public class CorridaService {
	
	@Autowired
	private CorridaRepository corridaRepository;

	public Corrida incluir(Corrida corrida) {
		return corridaRepository.save(corrida);
	}
	
	public List<Corrida> obterLista() {
		return corridaRepository.findAll();
	}
	
/*	
	public Optional<Corrida> obterPorId(Integer id){
		return corridaRepository.findById(id);
	}
*/
	
	public Corrida obterPorId(Integer id){
		return corridaRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Corrida com o ID "+id+" não foi encontrada!"));
	}
	

	public Corrida alterar(Integer id, Corrida corridaAtualizada) {

		Corrida corridaExistente = obterPorId(id);	// ja temos o tratamento do erro no obterPorId, estamos reaproveitando
		
		//processo de alteração
		//o uso do DTO seria interessante, estudar sobre isso!
		//existe a possibilidade de alterar somente 1 campo
		
		corridaExistente.setNome(corridaAtualizada.getNome()); 
		corridaExistente.setData(corridaAtualizada.getData());
		corridaExistente.setFezParaTempo(corridaAtualizada.isFezParaTempo());
		corridaExistente.setModalidadeEscolhida(corridaAtualizada.getModalidadeEscolhida());
		corridaExistente.setPrecisouHotel(corridaAtualizada.isPrecisouHotel());
		corridaExistente.setTamanhoKit(corridaAtualizada.getTamanhoKit());
		corridaExistente.setTempoFinal(corridaAtualizada.getTempoFinal());
		corridaExistente.setValorInscricao(corridaAtualizada.getValorInscricao());
		
		return corridaRepository.save(corridaExistente);
	}
	
	public void excluir(Integer id) {
		
		Corrida corridaExistente = obterPorId(id);
		
		//corridaRepository.deleteById(id);
		//ou
		corridaRepository.delete(corridaExistente);
		
	}
	
	public List<Corrida> obterPorNome(String nome) {
		return corridaRepository.findByNomeContainingIgnoreCase(nome);
	}
	
	//obterDisponivel GET obterFezParaTempo
	public List<Corrida> obterFezParaTempoSim() {
		return corridaRepository.findByFezParaTempo(true);
		
	}
	
	public List<Corrida> obterFezParaTempoNao() {
		return corridaRepository.findByFezParaTempo(false);
		
	}
	
}
