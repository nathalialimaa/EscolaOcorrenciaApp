package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.dto.EstudanteDTO;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Estudante;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository.EstudanteRepository;

@Service
public class EstudanteService {
    private final EstudanteRepository repo;

    public EstudanteService(EstudanteRepository repo) {
        this.repo = repo;
    }

    public void create(EstudanteDTO dto) {
        Estudante e = new Estudante();
        e.setMatricula(dto.getMatricula());
        e.setNome(dto.getNome());
        e.setCurso(dto.getCurso());
        e.setAnoEntrada(dto.getAnoEntrada());

        repo.create(e);
    }

    public void update(EstudanteDTO dto) {
        Estudante e = new Estudante();
        e.setMatricula(dto.getMatricula());
        e.setNome(dto.getNome());
        e.setCurso(dto.getCurso());
        e.setAnoEntrada(dto.getAnoEntrada());
        repo.update(e);
    }

    public List<Estudante> findAll() {
        return repo.findAll();
    }

    public Estudante getByMatriculaOrThrow(String matricula) {
        return repo.findByMatricula(matricula)
                .orElseThrow(
                        () -> new IllegalArgumentException("Estudante de matricula " + matricula + " não encontrado."));
    }

}
