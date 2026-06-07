# Academia API - Persistência Poliglota

API REST de uma rede de academias que usa três bancos ao mesmo tempo:

- **H2** (em memória) para os dados transacionais: alunos, planos, instrutores, treinos.
- **MongoDB** para documentos flexíveis: avaliações físicas.
- **Redis** para dados voláteis: tokens de acesso da catraca (expiram em 5 min).

## Requisitos

- Java 21
- Maven 3.9+
- Docker (para Mongo e Redis)

## Como rodar

Sobe o Mongo e o Redis:

```bash
docker compose up -d
```

Sobe a aplicação:

```bash
mvn spring-boot:run
```

A API fica em `http://localhost:8080`.

## Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| POST | `/alunos` | Cadastra um aluno |
| GET | `/alunos/ativos` | Lista só os alunos ativos |
| POST | `/treinos` | Cadastra um treino (vinculado a um instrutor) |
| GET | `/treinos/ranking` | Ranking de alunos por treinos concluídos |
| POST | `/avaliacoes` | Cadastra uma avaliação física (Mongo) |
| GET | `/avaliacoes/aluno/{alunoId}` | Avaliações de um aluno |
| POST | `/acesso/token/{alunoId}` | Gera token da catraca (5 min) |
| GET | `/acesso/validar/{token}` | Valida se o token ainda está ativo |
| GET | `/actuator/health` | Status da aplicação |

H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:academia`, user `sa`, sem senha).

## Exemplos de payload

Cadastrar aluno:

```json
{
  "nome": "Ana Costa",
  "email": "ana@email.com",
  "dataNascimento": "1998-07-14",
  "ativo": true,
  "planoId": 1
}
```

Cadastrar treino:

```json
{
  "nome": "Treino Full Body",
  "focoPrincipal": "Condicionamento",
  "instrutorId": 1
}
```

Cadastrar avaliação física:

```json
{
  "alunoId": 1,
  "peso": 78.5,
  "altura": 1.80,
  "percentualGordura": 16.2,
  "anotacoesMedicas": "Pressão controlada, liberado para carga."
}
```
