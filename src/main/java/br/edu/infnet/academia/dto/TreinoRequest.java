package br.edu.infnet.academia.dto;

public record TreinoRequest(
        String nome,
        String focoPrincipal,
        Long instrutorId
) {
}
