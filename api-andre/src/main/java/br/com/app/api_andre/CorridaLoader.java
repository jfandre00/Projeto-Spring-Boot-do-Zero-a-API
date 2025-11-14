package br.com.app.api_andre;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import br.com.app.api_andre.model.domain.Corrida;
import br.com.app.api_andre.model.service.CorridaService;

@Component
public class CorridaLoader implements ApplicationRunner {

    @Autowired
    private CorridaService corridaService;

    @Override
    public void run(ApplicationArguments args) throws Exception {
    	
    	
    	// INCLUSÃO
    	
    	Corrida corridaCadastrada = null;
        
        Corrida c1 = new Corrida();
        c1.setNome("Maratona de SP");
        c1.setData("2025-01-01");
        c1.setModalidadeEscolhida(42);
        c1.setTamanhoKit('M');
        c1.setValorInscricao(201.99);
        c1.setPrecisouHotel(true);
        c1.setFezParaTempo(false);
        c1.setTempoFinal("3:15:01");

        corridaCadastrada = corridaService.incluir(c1);
        System.out.println("Inclusão da corrida " + corridaCadastrada.getNome() + "[" + corridaCadastrada.getId() + "]");

        Corrida c2 = new Corrida();
        c2.setNome("Track and Field");
        c2.setData("2024-01-01");
        c2.setModalidadeEscolhida(10);
        c2.setTamanhoKit('M');
        c2.setValorInscricao(189.99);
        c2.setPrecisouHotel(true);
        c2.setFezParaTempo(true);
        c2.setTempoFinal("45:01");

        corridaCadastrada = corridaService.incluir(c2);
        System.out.println("Inclusão da corrida " + corridaCadastrada.getNome() + "[" + corridaCadastrada.getId() + "]");

        Corrida c3 = new Corrida();
        c3.setNome("Maratona Corinthians Run");
        c3.setData("2025-12-20");
        c3.setModalidadeEscolhida(15);
        c3.setTamanhoKit('G');
        c3.setValorInscricao(99.99);
        c3.setPrecisouHotel(false);
        c3.setFezParaTempo(false);
        c3.setTempoFinal("1:05:09");

        corridaCadastrada = corridaService.incluir(c3);
        System.out.println("Inclusão da corrida " + corridaCadastrada.getNome() + "[" + corridaCadastrada.getId() + "]");
        
        //EXCLUSÃO
        
        /*
        try {
        	corridaService.excluir(2);
        	corridaService.excluir(10); // esse é para dar erro
        } catch (NoSuchElementException e) {
        	System.out.println("[ERRO] " + e.getMessage());
        }
        */
        
        //ALTERAÇÃO
        
        c3.setNome("Maratona de SP City no Frio");
        c3.setData("2025-12-20");
        c3.setModalidadeEscolhida(15);
        c3.setTamanhoKit('G');
        c3.setValorInscricao(99.99);
        c3.setPrecisouHotel(false);
        c3.setFezParaTempo(false);
        c3.setTempoFinal("1:05:09");

        corridaService.alterar(3, c3);
        
        /*
        List<String> equipes = new ArrayList<String>();
        equipes.add("Corinthians");
        equipes.add("Palmeiras");
        
        //foreach tipo da coleção - nome de objeto - nome da coleção
        
        for(String equipe : equipes) {
        	System.out.println("- " + equipe);
        }
        
        */
        
        //BUSCA
        
        List<Corrida> listaCorridas = corridaService.obterPorNome("Corrida");
        for(Corrida corrida : listaCorridas) {
        	System.out.println("Corrida: " + corrida.getTempoFinal());
        }
        
   
        
        
        System.out.println(Arrays.asList()); 

    }
}
