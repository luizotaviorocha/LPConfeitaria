# Confeitaria Demanda

Trabalho Prático - Linguagem de Programação II (IFSul).
API REST em **Spring Boot** para gerenciar o catálogo de uma confeitaria, com CRUD de três entidades:
**Categoria**, **Ingrediente** e **Produto**.

## Tecnologias

- Java 17 · Spring Boot (Web MVC, Data JPA, Validation)
- MySQL
- Lombok
- Insomnia (testes das requisições)

## Como executar

1. Crie o banco no MySQL (as tabelas são criadas/atualizadas automaticamente pelo Hibernate):
   ```sql
   CREATE DATABASE confeitaria_demanda_bd;
   ```
2. Ajuste usuário e senha em `src/main/resources/application.properties` (padrão: `root` / `123456`).
3. Execute:
   ```bash
   ./mvnw spring-boot:run
   ```
4. A API sobe em `http://localhost:8084`.

## Diagramas

| Diagrama | Imagem | Código-fonte (Mermaid) |
|---|---|---|
| Entidade-relacionamento (banco de dados) | [`docs/diagrama-er.png`](docs/diagrama-er.png) | [`docs/diagrama-er.mmd`](docs/diagrama-er.mmd) |
| Diagrama de classes | [`docs/diagrama-classes.png`](docs/diagrama-classes.png) | [`docs/diagrama-classes.mmd`](docs/diagrama-classes.mmd) |

### Diagrama entidade-relacionamento

```mermaid
erDiagram
    CATEGORIA ||--o{ PRODUTO : "classifica"
    PRODUTO ||--o{ PRODUTO_INGREDIENTE : "possui"
    INGREDIENTE ||--o{ PRODUTO_INGREDIENTE : "compoe"

    CATEGORIA {
        INT id PK
        VARCHAR_80 nome UK
        VARCHAR_200 descricao
        DECIMAL_5_2 margem_lucro
        TINYINT_1 ativo
    }
    INGREDIENTE {
        INT id PK
        VARCHAR_100 nome
        VARCHAR_20 unidade
        INT quantidade
        DOUBLE minimo
        DOUBLE custo
        DATE validade
        TINYINT_1 ativo
    }
    PRODUTO {
        INT id PK
        INT id_categoria FK
        VARCHAR_120 nome
        TEXT descricao
        DECIMAL_9_2 preco
        ENUM tipo
        INT estoque_pronto
        INT antecedencia_dias
        TINYINT_1 ativo
    }
    PRODUTO_INGREDIENTE {
        INT id_produto PK, FK
        INT id_ingrediente PK, FK
    }
```

- **Categoria 1:N Produto** — um produto pertence a uma categoria; uma categoria tem vários produtos.
- **Produto N:M Ingrediente** — resolvido pela tabela associativa `produto_ingrediente`.

### Diagrama de classes

![Diagrama de classes](docs/diagrama-classes.png)

### Modelo no MySQL Workbench

O script [`docs/confeitaria_demanda.sql`](docs/confeitaria_demanda.sql) cria o banco `confeitaria_demanda_bd` com as 4 tabelas.
Para gerar o modelo (`.mwb`) no Workbench: **File > New Model > File > Import > Reverse Engineer MySQL Create Script...**,
selecione o script, marque *Place imported objects on a diagram*, execute e salve com **File > Save Model**.

## Requisitos do trabalho

| Requisito | Onde |
|---|---|
| Diagrama entidade-relacionamento | `docs/diagrama-er.png` |
| Diagrama de classes | `docs/diagrama-classes.png` |
| Projeto Spring Boot (API REST) | este repositório |
| 3 tabelas/classes com CRUD | `Categoria`, `Ingrediente`, `Produto` |
| Cada CRUD com `id` + pelo menos 3 atributos (sem contar `ativo`) | ver tabela abaixo |
| Validações dos campos | Bean Validation nos `Dados*` (ver abaixo) |
| Requisições do Insomnia | `insomnia/confeitaria_demanda_insomnia.json` |

| Entidade | Atributos além do `id` e do `ativo` |
|---|---|
| Categoria | `nome`, `descricao`, `margemLucro` |
| Ingrediente | `nome`, `unidade`, `quantidade`, `minimo`, `custo`, `validade` |
| Produto | `nome`, `descricao`, `preco`, `tipo`, `estoquePronto`, `antecedenciaDias` (+ `categoria` e `ingredientes`) |

As três entidades possuem o campo `ativo` (exclusão lógica): o `DELETE` apenas marca `ativo = false`, e as listagens
retornam somente os registros ativos.

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| POST | `/categoria` · `/ingrediente` · `/produto` | Cadastrar |
| GET | `/categoria` · `/ingrediente` · `/produto` | Listar (paginado: `?page=0&size=10&sort=nome`) |
| GET | `/categoria/{id}` · `/ingrediente/{id}` · `/produto/{id}` | Buscar por id |
| PUT | `/categoria` · `/ingrediente` · `/produto` | Alterar (o `id` vai no corpo; só os campos enviados mudam) |
| DELETE | `/categoria/{id}` · `/ingrediente/{id}` · `/produto/{id}` | Remover (exclusão lógica) |

### Exemplos de corpo (JSON)

```json
// POST /categoria
{ "nome": "Bolos", "descricao": "Bolos de aniversario e festas", "margemLucro": 45.5 }

// POST /ingrediente
{ "nome": "Farinha de trigo", "unidade": "kg", "quantidade": 20, "minimo": 5, "custo": 6.5, "validade": "2027-12-31" }

// POST /produto
{ "categoriaId": 1, "ingredientesIds": [1], "nome": "Bolo de chocolate", "descricao": "Com brigadeiro",
  "preco": 85.9, "tipo": "ENCOMENDA", "estoquePronto": 0, "antecedenciaDias": 2 }
```

## Validações

| Entidade | Regras |
|---|---|
| Categoria | `nome` obrigatório (máx. 80, único) · `descricao` máx. 200 · `margemLucro` obrigatória, entre 0 e 100, até 2 casas decimais |
| Ingrediente | `nome` obrigatório (máx. 100) · `unidade` obrigatória (máx. 20) · `quantidade` ≥ 0 · `minimo` obrigatório e ≥ 0 · `custo` obrigatório e ≥ 0 · `validade` obrigatória e não pode ser data passada |
| Produto | `categoriaId` obrigatório (categoria ativa) · `ingredientesIds` com ao menos 1 (ingredientes ativos) · `nome` obrigatório (máx. 120) · `preco` obrigatório, ≥ 0, até 2 casas decimais · `tipo` = `ENCOMENDA` ou `PRONTA` · `estoquePronto` ≥ 0 · `antecedenciaDias` ≥ 0 |

Nas alterações (`PUT`) o `id` é obrigatório e os demais campos são opcionais, mas, se enviados, seguem as mesmas regras.

### Respostas de erro

| Situação | Status | Corpo |
|---|---|---|
| Campo inválido | `400` | `[{ "campo": "nome", "mensagem": "o nome deve ser informado" }]` |
| JSON malformado, `tipo` ou data inválidos | `400` | `{ "mensagem": "..." }` |
| Categoria/ingrediente inexistente ao cadastrar produto | `400` | `{ "mensagem": "categoria inexistente ou inativa" }` |
| Registro não encontrado (ou já removido) | `404` | `{ "mensagem": "categoria nao encontrada" }` |
| Nome de categoria repetido | `409` | `{ "mensagem": "..." }` |

## Testando no Insomnia

1. No Insomnia: **Import** → selecione `insomnia/confeitaria_demanda_insomnia.json`.
2. A coleção traz as pastas **1 - Categoria**, **2 - Ingrediente** e **3 - Produto**, cada uma com
   cadastrar, listar, buscar por id, alterar, remover e requisições de teste de validação (`[Validacao] ...`).
3. Execute nesta ordem: cadastre uma categoria e um ingrediente antes de cadastrar um produto.
   O ambiente (*Base Environment*) define `base_url` e os ids usados nas rotas (`categoria_id`, `ingrediente_id`, `produto_id`);
   ajuste-os se os ids gerados no seu banco forem diferentes.
