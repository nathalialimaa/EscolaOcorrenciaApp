package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository;

import java.util.List;
import java.util.Optional;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Professor;

public interface ProfessorRepository {
    void create(Professor p);

    Optional<Professor> findByCodigo(String codigo);

    List<Professor> findAll();

    void update(Professor p);
}
