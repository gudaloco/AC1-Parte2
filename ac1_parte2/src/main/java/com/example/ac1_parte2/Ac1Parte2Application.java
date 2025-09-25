package com.example.ac1_parte2;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.ac1_parte2.models.Diretor;
import com.example.ac1_parte2.models.Filme;
import com.example.ac1_parte2.respositories.DiretorRepository;
import com.example.ac1_parte2.respositories.FilmeRepository;

@SpringBootApplication
public class Ac1Parte2Application {

	@Bean
	public CommandLineRunner init(@Autowired DiretorRepository diretorRepository, @Autowired FilmeRepository filmeRepository){
		return args -> {
			Diretor a1 = diretorRepository.save(new Diretor(null, "Haruo Sotozoki", null));
			Diretor a2 = diretorRepository.save(new Diretor(null, "Hayao Miyazaki", null));

			filmeRepository.save(new Filme(null, "Demon Slayer", 156, a1));
			filmeRepository.save(new Filme(null, "Totoro", 86, a2));
			filmeRepository.save(new Filme(null, "A Viagem de Chihiro", 124, a2));

			System.out.println("\nFilmes com duração maior que 100 minutos: ");
			List<Filme> maior = filmeRepository.duracaoGreaterThan(100);
			maior.forEach(System.out::println);

			System.out.println("\nFilmes com duração menor que 100 minutos: ");
			List<Filme> menor = filmeRepository.duracaoLessThan(100);
			menor.forEach(System.out::println);

        	System.out.println("\nFilmes com título começando com 'A': ");
			List<Filme> comecaComA = filmeRepository.findByTituloStartingWith("A");
			comecaComA.forEach(System.out::println);

			System.out.println("\nDiretor que começa comn 'Ha' ");
			List<Diretor> comecaComHa = diretorRepository.findByNomeStartingWith("Ha");
			comecaComHa.forEach(System.out::println);

        	System.out.println("\nDiretor com filmes pelo ID: ");
        	Diretor diretorComFilmes = diretorRepository.FindDiretorFilmes(a1.getId());
        	System.out.println(diretorComFilmes);
        	diretorComFilmes.getFilmes().forEach(System.out::println);
		};

	}

	public static void main(String[] args) {
		SpringApplication.run(Ac1Parte2Application.class, args);
	}

}
