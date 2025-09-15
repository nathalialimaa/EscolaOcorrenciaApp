package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.controller.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.dto.OcorrenciaDTO;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Ocorrencia;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service.OcorrenciaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/ocorrencias")
public class OcorrenciaRestController {
    private final OcorrenciaService service;

    public OcorrenciaRestController(OcorrenciaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ocorrencia> list(@RequestParam(required = false) String codigoProfessor,
            @RequestParam String matriculaEstudante) {
        return service.listar(codigoProfessor, matriculaEstudante);
    }

    @PostMapping
    public void create(@RequestBody @Valid OcorrenciaDTO dto) {
        service.registrar(dto);
    }
}
