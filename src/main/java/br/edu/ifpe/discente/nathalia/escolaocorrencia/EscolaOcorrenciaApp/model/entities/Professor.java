package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Professor {
    private String codigo;
    private String nome;
    private String curso;
    private String materiaLecionada;

    @Override
    public String toString() {
        return "Professor [ codigo= " + codigo + ", nome= " + nome + ", curso= " + curso + ", materiaLecionada= "
                + materiaLecionada + " ]";
    }
}
