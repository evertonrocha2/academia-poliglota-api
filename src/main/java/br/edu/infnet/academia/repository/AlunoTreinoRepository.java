package br.edu.infnet.academia.repository;

import br.edu.infnet.academia.dto.RankingAluno;
import br.edu.infnet.academia.model.AlunoTreino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface AlunoTreinoRepository extends JpaRepository<AlunoTreino, Long> {

    // Ranking: conta os treinos concluidos por aluno, do maior para o menor
    @Query("""
            select a.id as alunoId, a.nome as nome, count(at) as totalConclusoes
            from AlunoTreino at
            join at.aluno a
            where at.statusConclusao = br.edu.infnet.academia.model.StatusConclusao.CONCLUIDO
            group by a.id, a.nome
            order by count(at) desc
            """)
    List<RankingAluno> buscarRanking();
}
