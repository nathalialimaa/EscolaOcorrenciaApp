CREATE DATABASE IF NOT EXISTS escola_ocorrencia;
USE escola_ocorrencia;

CREATE TABLE IF NOT EXISTS professor (
  codigo VARCHAR(30) PRIMARY KEY,
  nome   VARCHAR(120) NOT NULL,
  curso  VARCHAR(120) NOT NULL,
  materia_lecionada VARCHAR(120) NOT NULL
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS estudante (
  matricula   VARCHAR(30) PRIMARY KEY,
  nome        VARCHAR(120) NOT NULL,
  curso       VARCHAR(120) NOT NULL,
  ano_entrada INT NOT NULL CHECK (ano_entrada >= 1980)
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS ocorrencia (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  data_ocorrencia DATETIME NOT NULL,
  local_ocorrencia VARCHAR(120) NOT NULL,
  descricao TEXT NOT NULL,
  info_adicional TEXT NULL,
  professor_codigo VARCHAR(30) NOT NULL,
  estudante_matricula VARCHAR(30) NOT NULL,
  CONSTRAINT fk_oc_professor FOREIGN KEY (professor_codigo)
      REFERENCES professor(codigo) ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT fk_oc_estudante FOREIGN KEY (estudante_matricula)
      REFERENCES estudante(matricula) ON UPDATE CASCADE ON DELETE RESTRICT,
  INDEX idx_ocorrencia_data (data_ocorrencia),
  INDEX idx_ocorrencia_prof (professor_codigo),
  INDEX idx_ocorrencia_est (estudante_matricula)
) ENGINE=InnoDB;
