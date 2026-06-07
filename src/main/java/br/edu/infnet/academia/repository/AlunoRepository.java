package br.edu.infnet.academia.repository;

import br.edu.infnet.academia.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    // Usado no endpoint que lista somente os alunos ativos
    List<Aluno> findByAtivoTrue();
}
