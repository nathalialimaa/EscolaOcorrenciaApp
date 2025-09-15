package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProfessorDTO {
    @NotBlank
    @Size(max = 30)
    private String codigo;
    @NotBlank
    @Size(max = 120)
    private String nome;
    @NotBlank
    @Size(max = 120)
    private String curso;
    @NotBlank
    @Size(max = 120)
    private String materiaLecionada;
}
