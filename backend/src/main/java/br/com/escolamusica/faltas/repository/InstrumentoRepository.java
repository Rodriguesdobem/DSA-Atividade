package br.com.escolamusica.faltas.repository;

import br.com.escolamusica.faltas.entity.Instrumento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstrumentoRepository extends JpaRepository<Instrumento, Long> {
}

