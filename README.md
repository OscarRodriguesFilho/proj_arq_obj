# Mini Spotify API (Spring Boot)

## Descrição

Este projeto consiste no desenvolvimento de uma API REST em Java utilizando Spring Boot, com o objetivo de simular funcionalidades básicas de uma plataforma de streaming de música inspirada no Spotify.

A aplicação permite o gerenciamento de:

* Usuários
* Artistas
* Álbuns
* Músicas
* Playlists
* Curtidas (entidade adicional)

Além do CRUD tradicional, foram implementadas regras de negócio como reprodução de músicas, controle de permissões e geração de relatórios.

---

## Tecnologias Utilizadas

* Java 21
* Spring Boot 3
* Spring Web
* Spring Data JPA
* Hibernate
* H2 Database (em memória)
* Maven
* Lombok
* Swagger (OpenAPI)

---

## Arquitetura do Projeto

O projeto segue uma arquitetura em camadas:

```
controller → service → repository → entity
```

### Estrutura de pacotes

```
br.insper.minispotify
│
├── controller     → Endpoints REST
├── service        → Regras de negócio
├── repository     → Acesso ao banco de dados
├── entity         → Modelos de persistência
├── dto            → Objetos de entrada e saída
├── exception      → Tratamento de erros
├── enums          → Tipos enumerados
```

---

## Entidades

### Usuário

* id
* nome
* email
* tipoPlano (FREE, PREMIUM)
* ativo
* dataCriacao

### Artista

* id
* nome
* generoMusical
* paisOrigem
* ativo

### Álbum

* id
* titulo
* dataLancamento
* artista
* ativo

### Música

* id
* titulo
* duracaoSegundos
* numeroFaixa
* album
* artista
* totalReproducoes
* ativo

### Playlist

* id
* nome
* publica
* dataCriacao
* usuario
* musicas
* ativo

### Curtida (entidade adicional)

* id
* usuario
* musica
* dataCurtida
* ativo

---

## Relacionamentos

* Artista → Álbum (1:N)
* Álbum → Música (1:N)
* Usuário → Playlist (1:N)
* Playlist → Música (N:N)
* Usuário → Curtida (1:N)
* Música → Curtida (1:N)

---

## Endpoints

Todas as entidades possuem operações CRUD completas:

* POST /entidade
* GET /entidade
* GET /entidade/{id}
* PUT /entidade/{id}
* DELETE /entidade/{id} (exclusão lógica)

---

## Regras de Negócio

### Reproduzir música

```
POST /musicas/{id}/reproduzir
```

* Incrementa o número de reproduções
* Requer header: X-USER-ID
* Usuários inativos não podem reproduzir

---

### Adicionar música à playlist

```
POST /playlists/{playlistId}/musicas/{musicaId}
```

* Apenas o dono da playlist pode adicionar músicas
* Não permite adicionar a mesma música duas vezes

---

### Top 10 músicas mais reproduzidas

```
GET /relatorios/top-musicas
```

Retorna:

* título da música
* nome do artista
* total de reproduções

---

## Exclusão Lógica

As entidades não são removidas fisicamente do banco.

Ao realizar uma exclusão:

```java
ativo = false;
```

As consultas consideram apenas registros ativos.

---

## Como Executar o Projeto

### Pré-requisitos

* Java 21
* Maven ou Maven Wrapper

---

### Execução

No terminal, dentro da pasta do projeto:

```
./mvnw spring-boot:run
```

No Windows:

```
.\mvnw spring-boot:run
```

---

## Acessos

### Swagger (documentação da API)

```
http://localhost:8080/swagger-ui.html
```

ou

```
http://localhost:8080/swagger-ui/index.html
```

---

### H2 Database (console)

```
http://localhost:8080/h2-console
```

Configuração:

```
JDBC URL: jdbc:h2:mem:minispotify
User: sa
Password: (vazio)
```

---

## Exemplo de Requisição

### Criar usuário

```
POST /usuarios
```

```json
{
  "nome": "Oscar",
  "email": "oscar@email.com",
  "tipoPlano": "PREMIUM"
}
```

---

## Critérios Atendidos

* Modelagem correta das entidades e relacionamentos
* Implementação de CRUD completo
* Aplicação de regras de negócio
* Organização em camadas
* Uso de DTOs
* Tratamento de exceções
* Documentação com Swagger

---