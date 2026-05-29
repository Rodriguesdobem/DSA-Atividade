package br.com.escolamusica.faltas.dto;

import java.time.LocalDate;

public record AlunoResponse(Long id, String nome, LocalDate dataNascimento, boolean ativo) {
}

