package com.github.JVTorres93.LP2_labfinal.repository;

import com.github.JVTorres93.LP2_labfinal.model.Personagem;
import java.util.List;
import java.util.Optional;


public interface PersonagemRepository {

    // Contrato para salvar um novo Personagem (C - Create)
    Personagem save(Personagem personagem);

    // Contrato para buscar todos os Personagens (R - Read All)
    List<Personagem> findAll();

    // Contrato para buscar um Personagem pelo ID (R - Read One)
    Optional<Personagem> findById(Long id);

    // Contrato para deletar um Personagem pelo ID (D - Delete)
    void deleteById(Long id);
    
    // Contrato para verificar se um Personagem existe (Auxiliar)
    boolean existsById(Long id);

}