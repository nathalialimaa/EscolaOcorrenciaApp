package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository;

import java.util.List;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Ocorrencia;

public interface OcorrenciaRepository {
    void create(Ocorrencia o);

    List<Ocorrencia> findAll(String professorCodigo, String estudanteMatricula);
}
