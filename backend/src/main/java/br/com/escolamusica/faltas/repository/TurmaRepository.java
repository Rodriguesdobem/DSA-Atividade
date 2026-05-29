package br.com.escolamusica.faltas.repository;

import br.com.escolamusica.faltas.entity.Turma;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TurmaRepository extends JpaRepository<Turma, Long> {
    List<Turma> findByProfessorId(Long professorId);
}

