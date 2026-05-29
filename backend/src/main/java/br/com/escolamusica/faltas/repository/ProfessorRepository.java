package br.com.escolamusica.faltas.repository;

import br.com.escolamusica.faltas.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}

