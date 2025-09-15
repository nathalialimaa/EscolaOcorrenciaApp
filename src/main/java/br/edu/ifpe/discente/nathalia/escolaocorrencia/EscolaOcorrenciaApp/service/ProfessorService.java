package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.dto.ProfessorDTO;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Professor;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository.ProfessorRepository;

@Service
public class ProfessorService {
    private final ProfessorRepository repo;

    public ProfessorService(ProfessorRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public void create(ProfessorDTO dto) {
        Professor p = new Professor();
        p.setCodigo(dtos.getCodigo());
        p.setNome(dto.getNome());
        p.setCurso(dto.getCurso());
        p.setMateriaLecionada(dto.getMateriaLecionada());
        repo.create(p);
    }

    @Transactional
    public void update(ProfessorDTO dto) {
        Professor p = new Professor();
        p.setCodigo(dto.getCodigo());
        p.setNome(dto.getNome());
        p.setCurso(dto.getCurso());
        p.setMateriaLecionada(dto.getMateriaLecionada());
        repo.update(p);
    }

    public List<Professor> findAll() {
        return repo.findAll();
    }

    public Professor getByCodigoOrThrow(String codigo) {
        return repo.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("Professor de código: " + codigo + " não encontrado."));
    }
}
