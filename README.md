# Sistema Automotivo - Gestao de Estoque de Veiculos

## Descricao

Sistema CRUD orientado a objetos para gerenciar estoque de veiculos de uma
concessionaria. A aplicacao permite cadastrar marcas, modelos e veiculos,
consultar o estoque com filtros, atualizar informacoes e remover veiculos
vendidos ou descontinuados.

## Tecnologias Utilizadas

- Java 8
- Spring Boot 2.7.18
- Spring Web
- Spring Data JPA
- MySQL
- H2 para demonstracao local
- Maven
- HTML, CSS e JavaScript simples para a tela opcional

## Arquitetura

O projeto segue uma estrutura MVC/REST:

```text
src/main/java/com/megacar/estoque
  controller/   Endpoints REST
  model/        Entidades JPA e enum de status
  repository/   Interfaces Spring Data JPA
  service/      Regras de negocio e validacoes
```

## Como Executar

1. Instale Java 8 ou superior.
2. Instale Maven.
3. Entre na pasta do projeto:

```bash
cd SistemaAutomotivo
```

4. Execute:

```bash
mvn spring-boot:run
```

5. Acesse:

```text
http://localhost:8080
```

Por padrao, o projeto usa banco H2 em memoria para facilitar a demonstracao. O
arquivo `application.properties` tambem possui exemplo de configuracao MySQL.

## Como Usar com MySQL

1. Crie o banco usando:

```text
sql/schema_mysql.sql
```

2. No arquivo `src/main/resources/application.properties`, comente as linhas do
H2 e descomente as linhas do MySQL.

3. Ajuste usuario e senha do MySQL.

4. Execute novamente:

```bash
mvn spring-boot:run
```

## Endpoints REST

### Marcas

```http
GET    /api/marcas
GET    /api/marcas/{id}
POST   /api/marcas
PUT    /api/marcas/{id}
DELETE /api/marcas/{id}
```

Exemplo de cadastro:

```json
{
  "nome": "Toyota"
}
```

### Modelos

```http
GET    /api/modelos
GET    /api/modelos?marcaId=1
GET    /api/modelos/{id}
POST   /api/modelos
PUT    /api/modelos/{id}
DELETE /api/modelos/{id}
```

Exemplo:

```json
{
  "nome": "Corolla",
  "marca": {
    "id": 1
  }
}
```

### Veiculos

```http
GET    /api/veiculos
GET    /api/veiculos?marcaId=1&ano=2022&status=DISPONIVEL
GET    /api/veiculos/{id}
POST   /api/veiculos
PUT    /api/veiculos/{id}
DELETE /api/veiculos/{id}
```

Exemplo:

```json
{
  "marca": {
    "id": 1
  },
  "modelo": {
    "id": 1
  },
  "anoFabricacao": 2022,
  "cor": "Prata",
  "preco": 128900.00,
  "quilometragem": 32000,
  "status": "DISPONIVEL"
}
```

## Filtros Disponiveis

A rota `/api/veiculos` aceita:

- `marcaId`
- `modeloId`
- `ano`
- `precoMin`
- `precoMax`
- `status`

Exemplo:

```http
GET /api/veiculos?precoMax=130000&status=DISPONIVEL
```

## Como Executar os Testes

```bash
mvn test
```

## Regras de Negocio

- Marca e modelo sao obrigatorios no cadastro de veiculo.
- O modelo precisa pertencer a marca selecionada.
- Ano de fabricacao deve ser valido.
- Preco e quilometragem nao podem ser negativos.
- Status e obrigatorio.

## Licenca

Projeto academico para fins de estudo.
