package br.edu.infnet.academia.controller;

import br.edu.infnet.academia.dto.RankingAluno;
import br.edu.infnet.academia.dto.TreinoRequest;
import br.edu.infnet.academia.model.Treino;
import br.edu.infnet.academia.service.TreinoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/treinos")
public class TreinoController {

    private final TreinoService treinoService;

    public TreinoController(TreinoService treinoService) {
        this.treinoService = treinoService;
    }

    // Cadastra um treino ja vinculado a um instrutor
    @PostMapping
    public ResponseEntity<Treino> cadastrar(@RequestBody TreinoRequest request) {
        Treino treino = treinoService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(treino);
    }

    // Ranking dos alunos que mais concluiram treinos
    @GetMapping("/ranking")
    public List<RankingAluno> ranking() {
        return treinoService.ranking();
    }
}
