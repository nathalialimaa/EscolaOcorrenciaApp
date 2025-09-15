package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Ocorrencia {
    private Long id;
    private LocalDateTime data;
    private String local;
    private String descricao;
    private String infoAdicional;

    private Professor professor;
    private Estudante estudante;

    @Override
    public String toString() {
        return "Ocorrencia [ id= " + id + ", data= " + data + ", local= " + local + ", descricao= " + descricao
                + ", infoAdicional= " + infoAdicional + ", professor= " + professor + ", estudante= " + estudante
                + " ]";
    }
}
