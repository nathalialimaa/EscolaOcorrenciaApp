package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.controller.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.dto.ProfessorDTO;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Professor;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service.ProfessorService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/professores")
public class ProfessorRestController {
    private final ProfessorService service;

    public ProfessorRestController(ProfessorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Professor> list() {
        return service.findAll();
    }

    @PostMapping
    public void create(@RequestBody @Valid ProfessorDTO dto) {
        service.create(dto);
    }

    @PutMapping("/{codigo}")
    public void update(@PathVariable String codigo, @RequestBody @Valid ProfessorDTO dto) {
        dto.setCodigo(codigo);
        service.update(dto);
    }
}
