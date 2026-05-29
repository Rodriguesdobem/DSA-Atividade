package br.com.escolamusica.faltas.dto;

public record ResumoAlunoFaltas(
    Long alunoId,
    String aluno,
    Long turmaId,
    String turma,
    long totalFaltas,
    int totalAulasPrevistas,
    double percentualFaltas,
    boolean emRisco
) {
}

