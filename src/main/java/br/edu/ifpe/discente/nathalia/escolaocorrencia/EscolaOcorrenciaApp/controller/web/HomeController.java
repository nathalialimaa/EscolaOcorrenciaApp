package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service.EstudanteService;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service.OcorrenciaService;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.service.ProfessorService;

@Controller
public class HomeController {
    private final OcorrenciaService ocService;
    private final ProfessorService profService;
    private final EstudanteService estService;

    public HomeController(OcorrenciaService ocService, ProfessorService profService, EstudanteService estService) {
        this.ocService = ocService;
        this.profService = profService;
        this.estService = estService;
    }

    @GetMapping("/")
    public String index(@RequestParam(required = false) String codigoProfessor,
            @RequestParam(required = false) String matriculaEstudante, Model model) {
        model.addAttribute("ocorrencias", ocService.listar(codigoProfessor, matriculaEstudante));
        model.addAttribute("professores", profService.findAll());
        model.addAttribute("estudantes", estService.findAll());
        model.addAttribute("professorSelecionado", codigoProfessor);
        model.addAttribute("estudanteSelecionado", matriculaEstudante);

        return "index";
    }

}
