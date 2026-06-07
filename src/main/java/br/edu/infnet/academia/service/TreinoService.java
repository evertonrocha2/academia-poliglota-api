package br.edu.infnet.academia.service;

import br.edu.infnet.academia.dto.RankingAluno;
import br.edu.infnet.academia.dto.TreinoRequest;
import br.edu.infnet.academia.model.Instrutor;
import br.edu.infnet.academia.model.Treino;
import br.edu.infnet.academia.repository.AlunoTreinoRepository;
import br.edu.infnet.academia.repository.InstrutorRepository;
import br.edu.infnet.academia.repository.TreinoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TreinoService {

    private final TreinoRepository treinoRepository;
    private final InstrutorRepository instrutorRepository;
    private final AlunoTreinoRepository alunoTreinoRepository;

    public TreinoService(TreinoRepository treinoRepository,
                         InstrutorRepository instrutorRepository,
                         AlunoTreinoRepository alunoTreinoRepository) {
        this.treinoRepository = treinoRepository;
        this.instrutorRepository = instrutorRepository;
        this.alunoTreinoRepository = alunoTreinoRepository;
    }

    public Treino cadastrar(TreinoRequest request) {
        Instrutor instrutor = instrutorRepository.findById(request.instrutorId())
                .orElseThrow(() -> new IllegalArgumentException("Instrutor nao encontrado: " + request.instrutorId()));

        Treino treino = new Treino(request.nome(), request.focoPrincipal(), instrutor);
        return treinoRepository.save(treino);
    }

    public List<RankingAluno> ranking() {
        return alunoTreinoRepository.buscarRanking();
    }
}
