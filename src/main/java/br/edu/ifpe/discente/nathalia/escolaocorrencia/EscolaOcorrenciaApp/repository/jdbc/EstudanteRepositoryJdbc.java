package br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository.jdbc;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.db.DBException;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.model.entities.Estudante;
import br.edu.ifpe.discente.nathalia.escolaocorrencia.EscolaOcorrenciaApp.repository.EstudanteRepository;

@Repository
public class EstudanteRepositoryJdbc implements EstudanteRepository {
    private final JdbcTemplate jdbc;

    public EstudanteRepositoryJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void create(Estudante e) {
        try {
            jdbc.update("""
                    INSERT INTO estudante (matricula,nome,curso,ano_entrada)
                    VALUES (?,?,?,?)""",
                    e.getMatricula(), e.getNome(), e.getCurso(), e.getAnoEntrada());
        } catch (Exception ex) {
            throw new DBException(ex.getMessage());
        }
    }

    @Override
    public Optional<Estudante> findByMatricula(String matricula) {
        try {
            var list = jdbc.query("""
                    SELECT matricula,nome,curso,ano_entrada FROM estudante WHERE matricula=?""",
                    (rs, i) -> {
                        var e = new Estudante();
                        e.setMatricula(rs.getString("matricula"));
                        e.setNome(rs.getString("nome"));
                        e.setCurso(rs.getString("curso"));
                        e.setAnoEntrada(rs.getInt("ano_entrada"));
                        return e;
                    }, matricula);
            return list.stream().findFirst();
        } catch (Exception e) {
            throw new DBException(e.getMessage());
        }
    }

    @Override
    public List<Estudante> findAll() {
        try {
            return jdbc.query("""
                    SELECT matricula,nome,curso,ano_entrada
                    FROM estudante ORDER BY nome""",
                    (rs, i) -> {
                        var e = new Estudante();
                        e.setMatricula(rs.getString("matricula"));
                        e.setNome(rs.getString("nome"));
                        e.setCurso(rs.getString("curso"));
                        e.setAnoEntrada(rs.getInt("ano_entrada"));
                        return e;
                    });
        } catch (Exception ex) {
            throw new DBException(ex.getMessage());
        }
    }

    @Override
    public void update(Estudante e) {
        try {
            jdbc.update("""
                    UPDATE estudante SET nome=?, curso=?, ano_entrada=? WHERE matricula=?""",
                    e.getNome(), e.getCurso(), e.getAnoEntrada(), e.getMatricula());
        } catch (Exception ex) {
            throw new DBException(ex.getMessage());
        }
    }
}
