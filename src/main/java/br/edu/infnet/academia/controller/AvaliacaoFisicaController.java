package br.edu.infnet.academia.controller;

import br.edu.infnet.academia.model.AvaliacaoFisica;
import br.edu.infnet.academia.service.AvaliacaoFisicaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/avaliacoes")
public class AvaliacaoFisicaController {

    private final AvaliacaoFisicaService avaliacaoFisicaService;

    public AvaliacaoFisicaController(AvaliacaoFisicaService avaliacaoFisicaService) {
        this.avaliacaoFisicaService = avaliacaoFisicaService;
    }

    @PostMapping
    public ResponseEntity<AvaliacaoFisica> cadastrar(@RequestBody AvaliacaoFisica avaliacao) {
        AvaliacaoFisica salva = avaliacaoFisicaService.cadastrar(avaliacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    // Todas as avaliacoes de um aluno especifico
    @GetMapping("/aluno/{alunoId}")
    public List<AvaliacaoFisica> listarPorAluno(@PathVariable Long alunoId) {
        return avaliacaoFisicaService.listarPorAluno(alunoId);
    }
}
