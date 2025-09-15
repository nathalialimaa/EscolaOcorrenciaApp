package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.dto.OcorrenciaDTO;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service.EstudanteService;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service.OcorrenciaService;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service.ProfessorService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/ocorrencias")
public class OcorrenciaWebController {
    private final OcorrenciaService ocService;
    private final ProfessorService profService;
    private final EstudanteService estService;

    public OcorrenciaWebController(OcorrenciaService ocService, ProfessorService profService,
            EstudanteService estService) {
        this.ocService = ocService;
        this.profService = profService;
        this.estService = estService;
    }

    @GetMapping("/nova")
    public String form(Model model) {
        model.addAttribute("form", new OcorrenciaDTO());
        model.addAttribute("professores", profService.findAll());
        model.addAttribute("estudantes", estService.findAll());

        return "ocorrencias-nova";
    }

    @PostMapping("/nova")
    public String create(@Valid @ModelAttribute("form") OcorrenciaDTO dto, BindingResult br, Model model) {
        if (br.hasErrors()) {
            model.addAttribute("professores", profService.findAll());
            model.addAttribute("estudantes", estService.findAll());

            return "ocorrencias-nova";
        }

        ocService.registrar(dto);
        return "redirect:/";
    }
}
