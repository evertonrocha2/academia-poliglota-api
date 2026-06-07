package br.edu.infnet.academia.loader;

import br.edu.infnet.academia.model.*;
import br.edu.infnet.academia.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

// Popula o H2 logo na subida da aplicacao
@Component
public class CargaInicial implements CommandLineRunner {

    private final PlanoRepository planoRepository;
    private final InstrutorRepository instrutorRepository;
    private final AlunoRepository alunoRepository;
    private final TreinoRepository treinoRepository;
    private final AlunoTreinoRepository alunoTreinoRepository;

    public CargaInicial(PlanoRepository planoRepository,
                        InstrutorRepository instrutorRepository,
                        AlunoRepository alunoRepository,
                        TreinoRepository treinoRepository,
                        AlunoTreinoRepository alunoTreinoRepository) {
        this.planoRepository = planoRepository;
        this.instrutorRepository = instrutorRepository;
        this.alunoRepository = alunoRepository;
        this.treinoRepository = treinoRepository;
        this.alunoTreinoRepository = alunoTreinoRepository;
    }

    @Override
    public void run(String... args) {
        // Evita duplicar a carga se a aplicacao reiniciar com o banco preservado
        if (planoRepository.count() > 0) {
            return;
        }

        Plano basico = planoRepository.save(new Plano("Basico", new BigDecimal("99.90")));
        Plano premium = planoRepository.save(new Plano("Premium", new BigDecimal("199.90")));

        Instrutor carla = instrutorRepository.save(new Instrutor("Carla Mendes", "CREF 012345-G/SP"));
        Instrutor rafael = instrutorRepository.save(new Instrutor("Rafael Souza", "CREF 067890-G/RJ"));

        // Alguns alunos para os endpoints e o ranking terem dados
        Aluno joao = alunoRepository.save(
                new Aluno("Joao Pereira", "joao@email.com", LocalDate.of(1995, 3, 12), true, premium));
        Aluno maria = alunoRepository.save(
                new Aluno("Maria Lima", "maria@email.com", LocalDate.of(1990, 8, 25), true, basico));
        Aluno pedro = alunoRepository.save(
                new Aluno("Pedro Alves", "pedro@email.com", LocalDate.of(2000, 1, 5), false, basico));

        Treino peito = treinoRepository.save(new Treino("Treino A - Peito", "Hipertrofia", carla));
        Treino pernas = treinoRepository.save(new Treino("Treino B - Pernas", "Forca", carla));
        Treino cardio = treinoRepository.save(new Treino("Treino C - Cardio", "Resistencia", rafael));

        // Joao concluiu dois treinos, Maria concluiu um -> alimenta o ranking
        alunoTreinoRepository.save(new AlunoTreino(joao, peito, LocalDate.now().minusDays(30), StatusConclusao.CONCLUIDO));
        alunoTreinoRepository.save(new AlunoTreino(joao, pernas, LocalDate.now().minusDays(20), StatusConclusao.CONCLUIDO));
        alunoTreinoRepository.save(new AlunoTreino(joao, cardio, LocalDate.now().minusDays(5), StatusConclusao.EM_ANDAMENTO));
        alunoTreinoRepository.save(new AlunoTreino(maria, cardio, LocalDate.now().minusDays(10), StatusConclusao.CONCLUIDO));

        System.out.println("Carga inicial concluida: planos, instrutores e alunos cadastrados.");
    }
}
