package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Estudante {
    private String matricula;
    private String nome;
    private String curso;
    private int anoEntrada;

    @Override
    public String toString() {
        return "Estudante [ matricula= " + matricula + ", nome= " + nome + ", curso= " + curso + ", anoEntrada= "
                + anoEntrada + " ]";
    }
}
