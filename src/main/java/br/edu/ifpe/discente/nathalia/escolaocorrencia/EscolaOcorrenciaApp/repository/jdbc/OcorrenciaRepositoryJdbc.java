package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository.jdbc;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Ocorrencia;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository.OcorrenciaRepository;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository.jdbc.rowmapper.OcorrenciaRowMapper;

@Repository
public class OcorrenciaRepositoryJdbc implements OcorrenciaRepository {

    private final JdbcTemplate jdbc;

    public OcorrenciaRepositoryJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void create(Ocorrencia o) {
        jdbc.update(
                """
                        INSERT INTO ocorrencia
                            (data_ocorrencia, local_ocorrencia, descricao, info_adicional, professor_codigo, estudante_matricula)
                        VALUES
                            (?,?,?,?,?,?)""",
                Timestamp.valueOf(o.getData()), o.getLocal(), o.getDescricao(), o.getInfoAdicional(),
                o.getProfessor().getCodigo(), o.getEstudante().getMatricula());
    }

    @Override
    public List<Ocorrencia> findAll(String professorCodigo, String estudanteMatricula) {
        var sb = new StringBuilder("""
                  SELECT o.id, o.data_ocorrencia, o.local_ocorrencia, o.descricao, o.info_adicional,
                         p.codigo AS p_codigo, p.nome AS p_nome, p.curso AS p_curso, p.materia_lecionada AS p_materia,
                         e.matricula AS e_matricula, e.nome AS e_nome, e.curso AS e_curso, e.ano_entrada AS e_ano
                  FROM ocorrencia o
                  JOIN professor p ON p.codigo = o.professor_codigo
                  JOIN estudante e ON e.matricula = o.estudante_matricula
                  WHERE 1=1
                """);
        var params = new ArrayList<Object>();
        if (professorCodigo != null && !professorCodigo.isBlank()) {
            sb.append(" AND p.codigo = ?");
            params.add(professorCodigo);
        }
        if (estudanteMatricula != null && !estudanteMatricula.isBlank()) {
            sb.append(" AND e.matricula = ?");
            params.add(estudanteMatricula);
        }
        sb.append(" ORDER BY o.data_ocorrencia DESC, o.id DESC");
        return jdbc.query(sb.toString(), new OcorrenciaRowMapper(), params.toArray());
    }

}
