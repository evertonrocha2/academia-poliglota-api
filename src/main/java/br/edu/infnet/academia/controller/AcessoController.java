package br.edu.infnet.academia.controller;

import br.edu.infnet.academia.service.AcessoService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/acesso")
public class AcessoController {

    private final AcessoService acessoService;

    public AcessoController(AcessoService acessoService) {
        this.acessoService = acessoService;
    }

    // Gera o token da catraca valido por 5 minutos
    @PostMapping("/token/{alunoId}")
    public Map<String, Object> gerar(@PathVariable Long alunoId) {
        String token = acessoService.gerarToken(alunoId);
        return Map.of("alunoId", alunoId, "token", token, "validadeMinutos", 5);
    }

    // Verifica se o token ainda esta ativo na catraca
    @GetMapping("/validar/{token}")
    public Map<String, Object> validar(@PathVariable String token) {
        boolean ativo = acessoService.validar(token);
        return Map.of("token", token, "ativo", ativo);
    }
}
