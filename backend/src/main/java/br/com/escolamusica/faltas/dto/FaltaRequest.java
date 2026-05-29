package br.com.escolamusica.faltas.dto;

import java.time.LocalDate;

public record FaltaRequest(
    Long alunoId,
    Long turmaId,
    Long professorId,
    LocalDate dataAula,
    String observacao
) {
}

