package br.com.escolamusica.faltas.dto;

import java.time.LocalDate;

public record AlunoRequest(String nome, LocalDate dataNascimento) {
}

