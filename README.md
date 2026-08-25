[README.md](https://github.com/user-attachments/files/31398021/README.md)
# 🎬 API REST — Emissoras & Oscars

**Checkpoint 1 — Microservices and Web Engineering — 2º semestre/2026**

Grupo:
- `Henry Titotto` — `555421`
- `Marcus Vinicius Martinho Lucas` — `554616` 
---

## 📚 Descrição

API RESTful construída com **Spring Boot**, responsável pelo gerenciamento de **Emissoras de TV** e **Premiações do Oscar**, com operações de CRUD (Create, Read, Update, Delete) e persistência em banco de dados **MySQL**.

O projeto segue arquitetura em camadas: `Controller → Service → Repository`, com DTOs de entrada/saída convertidos por `Mapper` (ModelMapper), documentação **Swagger/OpenAPI**, **profiles** de configuração (`default` e `prd`) e é empacotado e executado via **Docker**.

> ℹ️ **Antes de usar:** em todos os comandos abaixo, substitua `<seu-usuario-dockerhub>` pelo seu usuário real do Docker Hub (ex: `docker pull joaosilva/cp02api02:latest`). O nome do repositório (`cp02api02`) deve ficar sempre em **minúsculo**, pois o Docker Hub não aceita letras maiúsculas em nomes de imagem/repositório.

---

## 🛠️ Tecnologias utilizadas

- Java 17
- Spring Boot 3.3.2 (Web, Data JPA, Validation)
- MySQL (mysql-connector-j)
- ModelMapper
- Springdoc OpenAPI / Swagger UI
- Docker

---

## ⚙️ Profiles de execução

O projeto possui dois profiles:

| Profile | Arquivo | Comportamento |
|---|---|---|
| **default** | `application.properties` | `ddl-auto=update` — cria/atualiza tabelas automaticamente. Uso local/desenvolvimento. |
| **prd** | `application-prd.properties` | `ddl-auto=none` — **nunca** cria ou altera banco/tabelas. Todas as variáveis de conexão são obrigatórias (sem valor padrão). Uso em produção. |

No profile `prd`, o banco de dados e as tabelas (`emissoras`, `oscars`) precisam já existir antes de subir a aplicação. Use o script `src/main/resources/migration-2026-24-08.sql` para criá-las manualmente.

O profile ativo é definido pela variável de ambiente `SPRING_PROFILES_ACTIVE` (ver seção de execução abaixo).

---

## 🐳 Executando via Docker Hub (forma recomendada)

### 1. Baixe a imagem

```bash
docker pull <seu-usuario-dockerhub>/cp02api02:latest
```

### 2. Suba um banco MySQL (se ainda não tiver um)

```bash
docker run -d --name mysql-checkpoint --rm \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=checkpoint \
  -p 3306:3306 \
  mysql
```

Aguarde uns 20-30 segundos até o MySQL terminar de inicializar (confira com `docker logs mysql-checkpoint` até aparecer `ready for connections`).

Se for rodar no profile `prd`, crie as tabelas antes (ddl-auto=none não cria nada):

```bash
docker exec -i mysql-checkpoint mysql -uroot -proot checkpoint < src/main/resources/migration-2026-24-08.sql
```

### 3. Rode o container da aplicação

**Profile default** (cria as tabelas sozinho, útil para teste rápido):

```bash
docker run -d --name checkpoint-api \
  -p 8080:8080 \
  -e DB_SERVER_URL=host.docker.internal \
  -e DB_SERVER_PORT=3306 \
  -e DB_SCHEMA=checkpoint \
  -e DB_USER=root \
  -e DB_PWD=root \
  <seu-usuario-dockerhub>/cp02api02:latest
```

**Profile prd** (produção — banco e tabelas devem já existir):

```bash
docker run -d --name checkpoint-api-prd \
  -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=prd \
  -e DB_SERVER_URL=host.docker.internal \
  -e DB_SERVER_PORT=3306 \
  -e DB_SCHEMA=checkpoint \
  -e DB_USER=root \
  -e DB_PWD=root \
  <seu-usuario-dockerhub>/cp02api02:latest
```

> No Linux, troque `host.docker.internal` pelo IP da bridge do Docker (`172.17.0.1`) ou rode com `--network host`.
> Se o MySQL estiver em outro container na mesma rede Docker, use o nome desse container como `DB_SERVER_URL`.

### 📋 Variáveis de ambiente

| Variável | Obrigatória em `prd`? | Descrição | Exemplo |
|---|---|---|---|
| `SPRING_PROFILES_ACTIVE` | Não (padrão: `default`) | Define o profile ativo (`default` ou `prd`) | `prd` |
| `DB_SERVER_URL` | Sim | Host do MySQL | `host.docker.internal` |
| `DB_SERVER_PORT` | Sim | Porta do MySQL | `3306` |
| `DB_SCHEMA` | Sim | Nome do banco de dados | `checkpoint` |
| `DB_USER` | Sim | Usuário do MySQL | `root` |
| `DB_PWD` | Sim | Senha do MySQL | `root` |

No profile `default`, todas as variáveis acima têm valor padrão (`host.docker.internal`, `3306`, `checkpoint`, `root`, `root`) e podem ser omitidas.

---

## 📖 Acessando o Swagger/OpenAPI

Com o container rodando, acesse no navegador:

```
http://localhost:8080/
```

(o Swagger UI está configurado na raiz da aplicação, via `springdoc.swagger-ui.path=/`)

A especificação OpenAPI em JSON fica disponível em:

```
http://localhost:8080/v3/api-docs
```

---

## 🏗️ Build e publicação da imagem no Docker Hub

Para reconstruir e publicar a imagem a partir do código-fonte:

```bash
# build da imagem
docker build -t <seu-usuario-dockerhub>/cp02api02:latest .

# login no Docker Hub
docker login

# publicação
docker push <seu-usuario-dockerhub>/cp02api02:latest
```

---

## 💻 Executando localmente sem Docker (desenvolvimento)

1. Suba um MySQL local (via Docker, como no passo 2 acima, ou instalado na máquina).
2. Rode a aplicação pela IDE (profile `default` é o padrão quando nenhum profile é ativado) ou via Maven:

```bash
./mvnw spring-boot:run
```

3. Acesse `http://localhost:8080/`.

---

## 📌 Endpoints da API

### 📺 Emissoras — `api/v1/emissoras`

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/v1/emissoras` | Criar emissora |
| GET | `/api/v1/emissoras` | Listar todas |
| GET | `/api/v1/emissoras/{id}` | Buscar por ID |
| PUT | `/api/v1/emissoras/{id}` | Atualizar |
| DELETE | `/api/v1/emissoras/{id}` | Deletar |

### 🏆 Oscars — `api/v1/oscars`

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/v1/oscars` | Criar registro |
| GET | `/api/v1/oscars` | Listar todos |
| GET | `/api/v1/oscars/{id}` | Buscar por ID |
| PUT | `/api/v1/oscars/{id}` | Atualizar |
| DELETE | `/api/v1/oscars/{id}` | Deletar |

### 🧪 Exemplo de JSON (POST — Oscar)

```json
{
  "filme": "Oppenheimer",
  "categoria": "Melhor Filme",
  "ano": 2024,
  "diretor": "Christopher Nolan",
  "descricao": "Filme premiado"
}
```

### 🧪 Exemplo de JSON (POST — Emissora)

```json
{
  "nome": "Globo",
  "pais": "Brasil",
  "anoFundacao": 1965,
  "canal": "4",
  "descricao": "Maior emissora do Brasil"
}
```

---

## 🧠 Observações

- O projeto segue o padrão em camadas (Controller → Service → Repository), com DTOs e Mapper para conversão entre entidade e API.
- As entidades utilizam nomenclatura singular e tabelas no plural (`emissoras`, `oscars`).
- No profile `prd`, o schema deve ser criado previamente — a aplicação nunca cria banco/tabelas automaticamente nesse profile.
