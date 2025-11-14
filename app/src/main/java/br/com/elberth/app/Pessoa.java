package br.com.elberth.app;

public class Pessoa {

	String nome;
	int idade;
	String endereco;
	boolean ehAtivo;
	//private double altura;
	//private double peso;
	
	public void apresentar() {
		System.out.println("Olá! O meu nome é " + nome + " e tenho " + idade + " anos!");
		System.out.println("Moro em " + endereco + ".");
		//System.out.println("Tenho " + altura + " de altura, e " + peso + " de peso.");
		System.out.println("Ativo: " + ehAtivo);
	}
	
	public void comer() {
		System.out.println(nome + " está comendo!!!");
	}	
	
	public int obterAnoNascimento() {
		
		int anoAtual = 2025;
		
		int anoNascimento = anoAtual - idade;
		
		return anoNascimento;
	}
	
	public boolean ehMaiorIdade() {
		
		boolean ehMaior = false;
		
		if(idade >= 18) {
			ehMaior = true;
		} else {
			ehMaior = false;
		}
		
		return ehMaior;
	}
	
	public void alterarNome(String novoNome) {
		
		System.out.println("O nome da pessoa foi alterado de " + nome + " para " + novoNome + "!");
		
		nome = novoNome;
	}
	
	public double calcularIMC(double peso, double altura) {
		
		double imc = 0;
		
		imc = peso / (altura * altura);
		
		return imc;
	}
}

