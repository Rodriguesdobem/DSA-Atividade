package br.com.escolamusica.faltas.dto;

import java.util.Set;

public record TurmaRequest(
    String nome,
    Long instrumentoId,
    Long professorId,
    Set<Long> alunoIds,
    int totalAulasPrevistas
) {
}

