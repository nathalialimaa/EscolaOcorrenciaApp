package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.dto.EstudanteDTO;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service.EstudanteService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/estudantes")
public class EstudanteWebController {
    private final EstudanteService service;

    public EstudanteWebController(EstudanteService service) {
        this.service = service;
    }

    @GetMapping
    public String page(Model model) {
        model.addAttribute("estudantes", service.findAll());
        model.addAttribute("estudanteForm", new EstudanteDTO());
        return "estudantes";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("estudanteForm") EstudanteDTO dto, BindingResult br, Model model) {
        if (br.hasErrors()) {
            model.addAttribute("estudantes", service.findAll());
            return "estudantes";
        }

        service.create(dto);
        return "redirect:/estudantes";
    }

    @PostMapping("/{matricula}/atualizar")
    public String update(@PathVariable String matricula, @Valid @ModelAttribute("est") EstudanteDTO dto,
            BindingResult br, Model model) {
        dto.setMatricula(matricula);

        if (br.hasErrors()) {
            model.addAttribute("estudantes", service.findAll());
            model.addAttribute("estudanteForm", new EstudanteDTO());

            return "estudantes";
        }

        service.update(dto);
        return "redirect:/estudantes";
    }
}
