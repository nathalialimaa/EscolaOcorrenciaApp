package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository.jdbc;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.db.DBException;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Professor;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository.ProfessorRepository;

@Repository
public class ProfessorRepositoryJdbc implements ProfessorRepository {

    private final JdbcTemplate jdbc;

    public ProfessorRepositoryJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void create(Professor p) {
        try {
            jdbc.update("""
                    INSERT INTO professor (codigo,nome,curso,materia_lecionada)
                    VALUES (?,?,?,?)""",
                    p.getCodigo(), p.getNome(), p.getCurso(), p.getMateriaLecionada());
        } catch (Exception e) {
            throw new DBException(e.getMessage());
        }
    }

    @Override
    public Optional<Professor> findByCodigo(String codigo) {
        try {
            var list = jdbc.query("""
                    SELECT codigo, nome, curso, materia_lecionada
                    FROM professor WHERE codigo = ?""",
                    (rs, i) -> {
                        var p = new Professor();
                        p.setCodigo(rs.getString("codigo"));
                        p.setNome(rs.getString("nome"));
                        p.setCurso(rs.getString("curso"));
                        p.setMateriaLecionada(rs.getString("materia_lecionada"));
                        return p;
                    }, codigo);
            return list.stream().findFirst();
        } catch (Exception e) {
            throw new DBException(e.getMessage());
        }
    }

    @Override
    public List<Professor> findAll() {
        try {
            return jdbc.query("""
                    SELECT codigo, nome, curso, materia_lecionada
                    FROM professor ORDER BY nome""",
                    (rs, i) -> {
                        var p = new Professor();
                        p.setCodigo(rs.getString("codigo"));
                        p.setNome(rs.getString("nome"));
                        p.setCurso(rs.getString("curso"));
                        p.setMateriaLecionada(rs.getString("materia_lecionada"));
                        return p;
                    });
        } catch (Exception e) {
            throw new DBException(e.getMessage());
        }
    }

    @Override
    public void update(Professor p) {
        try {
            jdbc.update("""
                    UPDATE professor SET nome=?, curso=?, materia_lecionada=?
                    WHERE codigo=?""",
                    p.getNome(), p.getCurso(), p.getMateriaLecionada(), p.getCodigo());
        } catch (Exception e) {
            throw new DBException(e.getMessage());
        }
    }
}
