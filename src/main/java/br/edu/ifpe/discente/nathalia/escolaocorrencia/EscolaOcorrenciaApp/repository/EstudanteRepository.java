package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository;

import java.util.List;
import java.util.Optional;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Estudante;

public interface EstudanteRepository {
    void create(Estudante e);

    Optional<Estudante> findByMatricula(String matricula);

    List<Estudante> findAll();

    void update(Estudante e);
}
