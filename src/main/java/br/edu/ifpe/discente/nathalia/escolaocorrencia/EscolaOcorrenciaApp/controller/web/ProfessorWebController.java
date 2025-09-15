package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.dto.ProfessorDTO;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service.ProfessorService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/professores")
public class ProfessorWebController {
    private final ProfessorService service;

    public ProfessorWebController(ProfessorService service) {
        this.service = service;
    }

    @GetMapping
    public String page(Model model) {
        model.addAttribute("professores", service.findAll());
        model.addAttribute("professorForm", new ProfessorDTO());

        return "professores";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("professorForm") ProfessorDTO dto, BindingResult br, Model model) {
        if (br.hasErrors()) {
            model.addAttribute("professores", service.findAll());
            return "professores";
        }

        service.create(dto);
        return "redirect:/professores";
    }

    @PostMapping("/{codigo}/atualizar")
    public String update(@PathVariable String codigo,
            @Valid @ModelAttribute("prof") ProfessorDTO dto,
            BindingResult br, Model model) {
        dto.setCodigo(codigo);

        if (br.hasErrors()) {
            model.addAttribute("professores", service.findAll());
            model.addAttribute("professorForm", new ProfessorDTO());
            return "professores";
        }

        service.update(dto);
        return "redirect:/professores";
    }
}
