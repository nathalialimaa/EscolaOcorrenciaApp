package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.controller.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.dto.EstudanteDTO;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Estudante;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service.EstudanteService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/estudantes")
public class EstudanteRestController {
    private final EstudanteService service;

    public EstudanteRestController(EstudanteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Estudante> list() {
        return service.findAll();
    }

    @PostMapping
    public void create(@RequestBody @Valid EstudanteDTO dto) {
        service.create(dto);
    }

    @PutMapping("/{matricula}")
    public void update(@PathVariable String matricula, @RequestBody @Valid EstudanteDTO dto) {
        dto.setMatricula(matricula);
        service.update(dto);
    }
}
