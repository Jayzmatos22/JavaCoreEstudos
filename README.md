# Java Core + SQL — Estudos

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker&logoColor=white)
![pgAdmin](https://img.shields.io/badge/pgAdmin-4-336791?logo=postgresql&logoColor=white)

Exercícios resolvidos nos meus estudos de **Java Core** e **SQL (PostgreSQL)**, organizados por assunto.

```
pom.xml              → build Maven (Java 21 + JUnit)
src/
├── main/java/       → exercícios de Java Core
├── test/java/       → testes JUnit (mesmos pacotes do main)
└── sql/             → scripts SQL + docker-compose do Postgres
```

---

## ☕ Java Core — `src/main/java`

Feito entre 01/09/2026 e 04/10/2026.

| Pasta | Exercício | Classe |
|---|---|---|
| `comparator` | Fila de triagem hospitalar (prioridade/idade/espera, nullsLast em dois níveis) | `TriagemHospitalar` |
| `streams` | Produto mais barato com estoque | `ProdutoMaisBarato` |
| `streams` | Produto mais caro | `ProdutoMaisCaro` |
| `streams` | Todos os empatados no preço mínimo | `EmpatadosNoMenorPreco` |
| `groupingby` | Série completa de groupingBy + downstream | `GroupingByExercicios` |
| `groupingby` | groupingBy com usuários/bancos: joining, summarizing, filtering, dois níveis | `GroupingByUsuarios` |
| `collectors` | Média isolada vs summarizingDouble | `EstatisticasSaldo` |
| `enums` | Consultas sobre enum: busca por código, ordenação, índice com toMap | `BancoConsultas` |
| `map` | Série completa de HashMap | `HashMapExercicios` |
| `equalshashcode` | Contrato equals/hashCode quebrado de propósito | `ContratoQuebrado` |
| `sorted` | Série completa de sorted | `SortedExercicios` |
| `excecoes` | Busca que lança, causa, try-with-resources, fail fast | `ExcecoesExercicios` |
| `vetores` | Vetor comum, busca, algoritmos e recursividade | `VetorComum`, `Busca`, `Algoritmos`, `Recursividade` |
| `modelo` | `Produto`, `Usuario`, `BancoEnum` e as massas de dados compartilhadas | — |

### Rodando

O projeto usa o **Maven Wrapper**, então não precisa ter o Maven instalado.

PowerShell:

```powershell
.\mvnw.cmd compile
java -cp target/classes sorted.SortedExercicios
```

Bash:

```bash
./mvnw compile
java -cp target/classes sorted.SortedExercicios
```

### Testes

Os testes ficam em `src/test/java`, espelhando os pacotes de `src/main/java`.

```powershell
.\mvnw.cmd test                              # roda todos
.\mvnw.cmd test -Dtest=FineCalculatorTest    # roda uma classe só
```

> No IntelliJ, abra o `pom.xml` e clique em **Load Maven Project**. Depois disso os testes rodam pelo ícone ▶ ao lado de cada `@Test`.

---

## 🐘 SQL — `src/sql`

PostgreSQL 16 rodando no Docker, com pgAdmin para executar as queries.
Domínio usado nos exercícios: **livros e autores** (`livro` N → 1 `autor`).

| Arquivo | Conteúdo |
|---|---|
| `docker-compose.yml` | Postgres 16 (porta `5432`) + pgAdmin 4 (porta `5050`) |
| `01-ddl.sql` | `CREATE DATABASE`, `CREATE TABLE`, `GENERATED ALWAYS AS IDENTITY`, `ALTER TABLE ... ADD COLUMN`, chave estrangeira com `REFERENCES` |
| `02-seed.sql` | `INSERT` simples e com várias linhas, valores `NULL` |
| `dml.sql` | `UPDATE`, `DELETE` e transação com `BEGIN` / `ROLLBACK` |
| `03-queries.sql` | Consultas (detalhes abaixo) |

### O que tem em `03-queries.sql`

| Assunto | Conceitos |
|---|---|
| Select e filtros | `SELECT`, `WHERE`, `AND`/`OR`, `IS NULL` / `IS NOT NULL`, `ILIKE` |
| Agregação | `COUNT(*)` vs `COUNT(coluna)`, `MIN`, `MAX`, `AVG`, `ROUND` |
| Agrupamento | `GROUP BY`, `HAVING`, `ORDER BY`, `DISTINCT`, `WHERE` antes do `GROUP BY` |
| Joins | `INNER JOIN`, `LEFT JOIN`, aliases, linhas sem correspondência (`WHERE ... IS NULL`), contagem por autor com `LEFT JOIN` + `GROUP BY` |

### Rodando

```powershell
cd src/sql
docker compose up -d
```

- pgAdmin: <http://localhost:5050> (login definido no `docker-compose.yml`)
- No pgAdmin, registre o servidor com host `db`, porta `5432`, usuário `postgres`.
- Rode os scripts por trechos no **Query Tool**, na ordem: `01-ddl` → `02-seed` → `dml` → `03-queries`.

> As senhas do compose são só para estudo local. Não reutilize em nada real.
