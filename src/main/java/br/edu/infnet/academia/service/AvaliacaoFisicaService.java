package br.edu.infnet.academia.service;

import br.edu.infnet.academia.model.AvaliacaoFisica;
import br.edu.infnet.academia.repository.AvaliacaoFisicaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AvaliacaoFisicaService {

    private final AvaliacaoFisicaRepository avaliacaoFisicaRepository;

    public AvaliacaoFisicaService(AvaliacaoFisicaRepository avaliacaoFisicaRepository) {
        this.avaliacaoFisicaRepository = avaliacaoFisicaRepository;
    }

    public AvaliacaoFisica cadastrar(AvaliacaoFisica avaliacao) {
        return avaliacaoFisicaRepository.save(avaliacao);
    }

    public List<AvaliacaoFisica> listarPorAluno(Long alunoId) {
        return avaliacaoFisicaRepository.findByAlunoId(alunoId);
    }
}
