package br.com.escolamusica.faltas.dto;

public record TurmaResponse(
    Long id,
    String nome,
    String instrumento,
    String professor,
    int totalAlunos,
    int totalAulasPrevistas
) {
}

