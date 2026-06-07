package br.edu.infnet.academia.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;

// Token temporario da catraca, guardado no Redis com expiracao automatica
@Service
public class AcessoService {

    private static final String PREFIXO = "acesso:";
    private static final Duration VALIDADE = Duration.ofMinutes(5);

    private final StringRedisTemplate redisTemplate;

    public AcessoService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public String gerarToken(Long alunoId) {
        String token = UUID.randomUUID().toString();
        // O proprio Redis descarta a chave depois de 5 minutos
        redisTemplate.opsForValue().set(PREFIXO + token, String.valueOf(alunoId), VALIDADE);
        return token;
    }

    public boolean validar(String token) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(PREFIXO + token));
    }
}
