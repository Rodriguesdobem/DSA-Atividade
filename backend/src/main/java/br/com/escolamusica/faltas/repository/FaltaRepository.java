package br.com.escolamusica.faltas.repository;

import br.com.escolamusica.faltas.entity.Falta;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FaltaRepository extends JpaRepository<Falta, Long> {
    boolean existsByAlunoIdAndTurmaIdAndDataAula(Long alunoId, Long turmaId, LocalDate dataAula);
    long countByAlunoIdAndTurmaId(Long alunoId, Long turmaId);
    List<Falta> findByAlunoId(Long alunoId);
    List<Falta> findByTurmaId(Long turmaId);
}

