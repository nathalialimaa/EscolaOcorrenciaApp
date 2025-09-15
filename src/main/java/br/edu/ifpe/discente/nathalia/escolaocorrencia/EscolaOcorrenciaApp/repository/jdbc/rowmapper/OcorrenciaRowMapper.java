package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository.jdbc.rowmapper;

import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Estudante;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Ocorrencia;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Professor;

public class OcorrenciaRowMapper implements RowMapper<Ocorrencia> {

    @Override
    public Ocorrencia mapRow(ResultSet rs, int rowNum) throws SQLException {
        Professor p = new Professor();
        p.setCodigo(rs.getString("p_codigo"));
        p.setNome(rs.getString("p_nome"));
        p.setCurso(rs.getString("p_curso"));
        p.setMateriaLecionada(rs.getString("p_materia"));

        Estudante e = new Estudante();
        e.setMatricula(rs.getString("e_matricula"));
        e.setNome(rs.getString("e_nome"));
        e.setCurso(rs.getString("e_curso"));
        e.setAnoEntrada(rs.getInt("e_ano"));

        Ocorrencia o = new Ocorrencia();
        o.setId(rs.getLong("id"));
        o.setData(rs.getTimestamp("data_ocorrencia").toLocalDateTime());
        o.setLocal(rs.getString("local_ocorrencia"));
        o.setDescricao(rs.getString("descricao"));
        o.setInfoAdicional(rs.getString("info_adicional"));
        o.setProfessor(p);
        o.setEstudante(e);
        return o;
    }
}
