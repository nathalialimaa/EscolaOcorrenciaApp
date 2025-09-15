package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class OcorrenciaDTO {
    @NotNull
    private LocalDateTime data;
    @NotBlank
    @Size(max = 120)
    private String local;
    @NotBlank
    private String descricao;
    @Size(max = 4000)
    private String infoAdicional;

    @NotBlank
    private String professorCodigo;
    @NotBlank
    private String estudanteMatricula;
}
