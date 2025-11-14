package br.com.elberth.app;

public class PessoaTeste {

	public static void main(String[] args) {
		
		
		Pessoa p1 = new Pessoa();
		p1.ehAtivo = false;
		p1.endereco = "Maricá";
		p1.idade = 47;
		p1.nome = "Elberth";
		p1.apresentar();
		
		Pessoa p2 = new Pessoa();
		p2.ehAtivo = true;
		p2.endereco = "Rio de Janeiro";
		p2.idade = 25;
		p2.nome = "Maria";
		p2.comer();
		
		Pessoa p3 = new Pessoa();
		p3.ehAtivo = true;
		p3.endereco = "Niterói";
		p3.idade = 13;
		p3.nome = "Elis";
		p3.alterarNome("Elis Moraes");
		p3.apresentar();

	}

}
