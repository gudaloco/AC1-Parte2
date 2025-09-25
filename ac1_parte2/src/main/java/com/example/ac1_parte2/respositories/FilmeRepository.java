package com.example.ac1_parte2.respositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ac1_parte2.models.Filme;

public interface FilmeRepository extends JpaRepository<Filme, Long> {
    List<Filme> duracaoGreaterThan(Integer duracao);

    List<Filme> duracaoLessThan(Integer duracao);

    List<Filme> findByTituloStartingWith(String titulo);

    Iterable<Filme> findByDuracaoLessThanEqual(int i);
}
