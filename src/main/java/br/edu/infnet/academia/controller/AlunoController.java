package br.edu.infnet.academia.controller;

import br.edu.infnet.academia.dto.AlunoRequest;
import br.edu.infnet.academia.model.Aluno;
import br.edu.infnet.academia.service.AlunoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping
    public ResponseEntity<Aluno> cadastrar(@RequestBody AlunoRequest request) {
        Aluno aluno = alunoService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(aluno);
    }

    // Lista apenas os alunos ativos
    @GetMapping("/ativos")
    public List<Aluno> listarAtivos() {
        return alunoService.listarAtivos();
    }
}
