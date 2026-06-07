package br.edu.infnet.academia.service;

import br.edu.infnet.academia.dto.AlunoRequest;
import br.edu.infnet.academia.model.Aluno;
import br.edu.infnet.academia.model.Plano;
import br.edu.infnet.academia.repository.AlunoRepository;
import br.edu.infnet.academia.repository.PlanoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final PlanoRepository planoRepository;

    public AlunoService(AlunoRepository alunoRepository, PlanoRepository planoRepository) {
        this.alunoRepository = alunoRepository;
        this.planoRepository = planoRepository;
    }

    public Aluno cadastrar(AlunoRequest request) {
        Plano plano = null;
        if (request.planoId() != null) {
            plano = planoRepository.findById(request.planoId())
                    .orElseThrow(() -> new IllegalArgumentException("Plano nao encontrado: " + request.planoId()));
        }

        boolean ativo = request.ativo() == null || request.ativo();
        Aluno aluno = new Aluno(request.nome(), request.email(), request.dataNascimento(), ativo, plano);
        return alunoRepository.save(aluno);
    }

    public List<Aluno> listarAtivos() {
        return alunoRepository.findByAtivoTrue();
    }
}
