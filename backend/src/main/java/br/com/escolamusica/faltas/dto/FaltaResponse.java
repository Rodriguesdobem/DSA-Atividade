package br.com.escolamusica.faltas.dto;

import java.time.LocalDate;

public record FaltaResponse(
    Long id,
    String aluno,
    String turma,
    String professor,
    LocalDate dataAula,
    String observacao
) {
}

