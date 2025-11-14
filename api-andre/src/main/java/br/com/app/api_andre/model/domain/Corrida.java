package br.com.app.api_andre.model.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Corrida {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id; 
	
	private String nome;
	private int modalidadeEscolhida;
	private String data;
	private double valorInscricao;
	private char tamanhoKit;
	private String tempoFinal;
	private boolean fezParaTempo;
	private boolean precisouHotel; 
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getModalidadeEscolhida() {
		return modalidadeEscolhida;
	}
	public void setModalidadeEscolhida(int modalidadeEscolhida) {
		this.modalidadeEscolhida = modalidadeEscolhida;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public double getValorInscricao() {
		return valorInscricao;
	}
	public void setValorInscricao(double valorInscricao) {
		this.valorInscricao = valorInscricao;
	}
	public char getTamanhoKit() {
		return tamanhoKit;
	}
	public void setTamanhoKit(char tamanhoKit) {
		this.tamanhoKit = tamanhoKit;
	}
	public String getTempoFinal() {
		return tempoFinal;
	}
	public void setTempoFinal(String tempoFinal) {
		this.tempoFinal = tempoFinal;
	}
	public boolean isFezParaTempo() {
		return fezParaTempo;
	}
	public void setFezParaTempo(boolean fezParaTempo) {
		this.fezParaTempo = fezParaTempo;
	}
	public boolean isPrecisouHotel() {
		return precisouHotel;
	}
	public void setPrecisouHotel(boolean precisouHotel) {
		this.precisouHotel = precisouHotel;
	}
	
	
	
}
