package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class EstudanteDTO {
    @NotBlank
    @Size(max = 30)
    private String matricula;
    @NotBlank
    @Size(max = 120)
    private String nome;
    @NotBlank
    @Size(max = 120)
    private String curso;
    @Min(1925)
    @Max(2100)
    private int anoEntrada;
}
