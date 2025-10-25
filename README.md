# API de Inventário - Loja Ágil 

Este projeto implementa uma API REST para gerenciamento de inventário (Categorias e Itens) usando Spring Boot, JPA e H2.

## 1. Modelagem Proposta

A modelagem foi definida com base nas regras de negócio:

### Entidade: `Categoria`
-   `id` (Long): Chave primária.
-   `nome` (String):
    -   `@Column(nullable=false, unique=true)`: Garante as regras de negócio de nome obrigatório e de não duplicação (CA-02) diretamente no banco de dados.

### Entidade: `Item`
-   `id` (Long): Chave primária.
-   `nome` (String):
    -   `@Column(nullable=false)`: Nome obrigatório.
-   `valor` (BigDecimal):
    -   `@Column(nullable=false)`: Valor obrigatório. Usamos `BigDecimal` para precisão monetária.
-   `categoria` (ManyToOne com `Categoria`):
    -   `@JoinColumn(nullable=false)`: Garante a regra de que todo item *deve* estar associado a uma categoria. O banco não aceitará um `categoria_id` nulo.

### Decisões de Implementação
1.  **DTOs (Data Transfer Objects)**: Foram criados DTOs de Request (`CategoriaRequestDTO`, `ItemRequestDTO`) e Response (`CategoriaResponseDTO`, `ItemResponseDTO`) para desacoplar a API das entidades de banco e aplicar validações.
2.  **Validação (`spring-boot-starter-validation`)**:
    -   `@NotBlank` nos nomes (Categoria e Item).
    -   `@NotNull` e `@PositiveOrZero` no valor do item.
    -   `@NotNull` no `categoriaId` do `ItemRequestDTO`.
    -   Um `@RestControllerAdvice` (`GlobalExceptionHandler`) captura erros de validação e retorna `400 Bad Request`.
3.  **Tratamento de Erros (Regras de Negócio)**:
    -   **CA-02 (Duplicada)**: O `CategoriaService` verifica `existsByNome()` antes de salvar. Se existir, lança `CategoriaDuplicadaException`, capturada pelo Handler que retorna `409 Conflict`.
    -   **CA-03 (Inexistente)**: O `ItemService` usa `findById().orElseThrow()` para buscar a categoria. Se não achar, lança `CategoriaNaoEncontradaException`, capturada pelo Handler que retorna `404 Not Found`.
4.  **Filtros (CA-04)**: A listagem de `GET /itens` usa `JpaSpecificationExecutor` para construir dinamicamente a consulta com os filtros opcionais de `nome` (parcial, case-insensitive) e `categoriaId`.

---

## 2. Como Executar

1.  Clone o repositório.
2.  Certifique-se de ter o Java 17 (ou superior) instalado.
3.  Execute a classe principal `InventarioApplication.java` pela sua IDE (IntelliJ).
4.  A API estará disponível em `http://localhost:8080`.
5.  O console do H2 (banco em memória) estará disponível em `http://localhost:8080/h2`.
    -   **JDBC URL:** `jdbc:h2:mem:lojaagil_db`
    -   **User Name:** `sa`
    -   **Password:** (deixe em branco)

---

## 2.1. Documentação Interativa (Swagger)

O projeto utiliza **SpringDoc (OpenAPI 3)** para gerar documentação interativa da API. Após iniciar a aplicação (conforme o Passo 2), você pode acessar a interface do Swagger no seu navegador:

-   **URL do Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

Nesta página, você pode visualizar todos os 4 endpoints, seus formatos de entrada (DTOs de Request) e saída (DTOs de Response), e **testá-los diretamente pelo navegador** usando o botão "Try it out".

---

## 3. Exemplos de Chamadas (cURL)

*Nota: Use `jq` para formatar a saída JSON (opcional).*

### CA-01: Cadastro de categoria (Sucesso)
```bash
curl -X POST http://localhost:8080/categorias \
-H "Content-Type: application/json" \
-d '{"nome": "Eletrônicos"}'
Resposta (Espera-se 201 Created):

JSON

{
  "id": 1,
  "nome": "Eletrônicos"
}
CA-02: Categoria duplicada (Erro)
Bash

# Tente cadastrar "Eletrônicos" novamente
curl -i -X POST http://localhost:8080/categorias \
-H "Content-Type: application/json" \
-d '{"nome": "Eletrônicos"}'
Resposta (Espera-se 409 Conflict):

HTTP/1.1 409 Conflict
...
{"erro":"Categoria com o nome 'Eletrônicos' já existe."}
CA-03: Cadastro de item com categoria inexistente (Erro)
Bash

curl -i -X POST http://localhost:8080/itens \
-H "Content-Type: application/json" \
-d '{
    "nome": "Mouse Gamer",
    "valor": 150.00,
    "categoriaId": 999
}'
Resposta (Espera-se 404 Not Found):

HTTP/1.1 404 Not Found
...
{"erro":"Categoria com ID 999 não encontrada."}
Cadastro de Item (Sucesso)
(Assumindo que a categoria com ID 1 existe)

Bash

curl -X POST http://localhost:8080/itens \
-H "Content-Type: application/json" \
-d '{
    "nome": "Mouse Óptico",
    "valor": 89.90,
    "categoriaId": 1
}'
Resposta (Espera-se 201 Created):

JSON

{
  "id": 1,
  "nome": "Mouse Óptico",
  "valor": 89.90,
  "categoriaId": 1,
  "categoriaNome": "Eletrônicos"
}
CA-04: Consulta paginada com filtros
(Cadastre mais itens para testar)

1. Listar tudo, ordenado por nome (padrão):

Bash

curl "http://localhost:8080/itens"
2. Filtrar por nome (case-insensitive) e ordenar por valor (desc):

Bash

# Busca por "mouse" e ordena do mais caro para o mais barato
curl "http://localhost:8080/itens?nome=mouse&sort=valor,desc"
3. Filtrar por categoria (ID 1) e paginar (página 0, 5 por página):

Bash

curl "http://localhost:8080/itens?categoriaId=1&page=0&size=5"