package br.edu.infnet.academia.repository;

import br.edu.infnet.academia.model.AvaliacaoFisica;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface AvaliacaoFisicaRepository extends MongoRepository<AvaliacaoFisica, String> {

    List<AvaliacaoFisica> findByAlunoId(Long alunoId);
}
