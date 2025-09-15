package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.dto.OcorrenciaDTO;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Estudante;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Ocorrencia;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Professor;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository.OcorrenciaRepository;

@Service
public class OcorrenciaService {
    private final OcorrenciaRepository repo;
    private final ProfessorService professorService;
    private final EstudanteService estudanteService;

    public OcorrenciaService(OcorrenciaRepository repo,
            ProfessorService ps,
            EstudanteService es) {
        this.repo = repo;
        this.professorService = ps;
        this.estudanteService = es;
    }

    public void registrar(OcorrenciaDTO dto) {
        Professor prof = professorService.getByCodigoOrThrow(dto.getProfessorCodigo());
        Estudante est = estudanteService.getByMatriculaOrThrow(dto.getEstudanteMatricula());

        Ocorrencia o = new Ocorrencia();
        o.setData(dto.getData());
        o.setLocal(dto.getLocal());
        o.setDescricao(dto.getDescricao());
        o.setInfoAdicional(dto.getInfoAdicional());
        o.setProfessor(prof);
        o.setEstudante(est);

        repo.create(o);
    }

    public List<Ocorrencia> listar(String codigoProfessor, String matriculaEstudante) {
        return repo.findAll(codigoProfessor, matriculaEstudante);
    }
}
