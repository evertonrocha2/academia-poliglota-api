package br.edu.infnet.academia.dto;

import java.time.LocalDate;

public record AlunoRequest(
        String nome,
        String email,
        LocalDate dataNascimento,
        Boolean ativo,
        Long planoId
) {
}
