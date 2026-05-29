package br.com.escolamusica.faltas.repository;

import br.com.escolamusica.faltas.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}

