# investment-manager

API REST de gestão de investimentos construída com Spring Boot e PostgreSQL.  
Projeto de estudo, parte de uma progressão deliberada rumo ao mercado backend Java.

---

## Por que esse projeto existe

Esse projeto é a evolução direta do finance-api.

Lá eu consolidei os quatro pilares de OOP, herança com JPA, polimorfismo real e lógica encadeada no Service. Aqui o objetivo foi diferente: aplicar padrões de engenharia que aparecem em sistemas reais de produção.

Não bastava fazer funcionar. Era preciso organizar cada responsabilidade no lugar certo — validação de formato no DTO, regra de negócio no Service, conversão entre camadas no Mapper, criação de subtipos na Factory.

Também foi o projeto onde eu entendi na prática por que separar o Model do que a API expõe não é burocracia, é controle.

---

## Novidades técnicas introduzidas nesse projeto

### Bean Validation
Nos projetos anteriores, validações simples eram feitas com `if` no Service. Aqui passei a usar anotações diretamente nos DTOs:

```java
@NotBlank(message = "Name is required")
private String name;

@Email(message = "Valid email is required")
private String email;
```

Ativadas com `@Valid` no Controller. A regra que segui: validações de **formato** ficam no DTO. Regras de **negócio** ficam no Service. Essa separação mantém o Service limpo e cada camada com uma responsabilidade.

### Mapper
Camada de conversão entre Request → Entity e Entity → Response. O Model nunca é exposto diretamente na resposta da API.

```java
AssetMapper.toResponse(asset)
InvestorMapper.toResponse(investor)
```

Isso permite controlar exatamente o que o usuário vê, sem expor campos sensíveis como CPF em listagens, e sem acoplar a API à estrutura do banco.

### Factory Pattern
No finance-api, a criação de subclasses usava `if/else` espalhado no Service. Aqui essa lógica foi encapsulada numa `AssetFactory`:

```java
Asset asset = AssetFactory.create(type, name, price, ticker, exchange, maturityDate, interestRate, symbol, network);
```

O Service não precisa saber qual subtipo criar, apenas repassa os dados. A Factory decide. Isso é o princípio de responsabilidade única aplicado na criação de objetos.

---

## O que foi mais difícil

Entender quando um campo vai no DTO, quando vai no Service e quando vai no Mapper.

O ponto de virada foi perceber que cada camada tem uma pergunta diferente:
- **DTO**: os dados estão no formato certo?
- **Service**: as regras de negócio estão sendo respeitadas?
- **Mapper**: como transformo um objeto em outro?

Também foi desafiador trabalhar com herança no Mapper. Para `Asset`, que é abstrato, o Mapper precisa identificar o subtipo real antes de montar a resposta:

```java
if (asset instanceof Stock stock) {
    return new AssetResponse(..., stock.getTicker(), stock.getExchange(), null, null, null, null);
}
```

---

## O que ainda está frágil — sendo honesto

- Mapper, ainda dependo de referência para montar o `toResponse` em casos com herança
- Stream com `.map()`, uso mas não explico com total confiança
- `instanceof` com cast direto, vi pela primeira vez nesse projeto
- Factory Pattern, entendi o conceito mas não sairia do zero sem referência

---

## Decisões de engenharia

**Por que usar Mapper em vez de retornar o Model direto?**  
O Model reflete a estrutura do banco. Expô-lo diretamente na API cria acoplamento — qualquer mudança no banco quebra o contrato da API. Com o Mapper, as duas camadas evoluem de forma independente.

**Por que a Factory recebe todos os campos e não um DTO?**  
A Factory é uma classe utilitária estática. Ela não conhece o contexto da requisição, apenas recebe os dados e decide qual subtipo criar. Passar um DTO criaria dependência entre a camada de fábrica e a camada de transporte.

**Por que as validações específicas de cada tipo de ativo ficam no Service e não no DTO?**  
O `AssetRequest` é compartilhado por três subtipos. `@NotBlank` no campo `ticker` rejeitaria qualquer criação de `CRYPTO` ou `FIXED_INCOME`, que não têm ticker. A regra "se for STOCK, ticker é obrigatório" é negócio, não formato.

**Por que `@Inheritance(strategy = InheritanceType.JOINED)` para Asset?**  
SINGLE_TABLE colocaria todos os campos de todos os subtipos na mesma tabela, com muitas colunas nulas. JOINED cria uma tabela por classe, `assets` com os campos comuns, `stocks`, `fixed_incomes` e `cryptos` com os específicos. Mais limpo e sem dados nulos no banco.

**Por que o PortfolioService injeta o InvestorService e não o InvestorRepository diretamente?**  
O InvestorService já tem `getInvestorById` com validação e lançamento de exceção. Ir direto no Repository replicaria lógica e quebraria o SRP.

---

## Arquitetura

```
com.murilodev.investment_manager
├── model
│   ├── Investor.java
│   ├── Portfolio.java
│   ├── Asset.java                  (classe abstrata)
│   ├── Stock.java
│   ├── FixedIncome.java
│   ├── Crypto.java
│   └── Investment.java
├── enums
│   ├── RiskProfile.java            (CONSERVATIVE, MODERATE, AGGRESSIVE)
│   └── AssetType.java              (STOCK, FIXED_INCOME, CRYPTO)
├── dto
│   ├── InvestorRequest.java
│   ├── InvestorResponse.java
│   ├── PortfolioRequest.java
│   ├── PortfolioResponse.java
│   ├── AssetRequest.java
│   ├── AssetResponse.java
│   ├── InvestmentRequest.java
│   └── InvestmentResponse.java
├── repository
│   ├── InvestorRepository.java
│   ├── PortfolioRepository.java
│   ├── AssetRepository.java
│   └── InvestmentRepository.java
├── service
│   ├── InvestorService.java
│   ├── PortfolioService.java
│   ├── AssetService.java
│   └── InvestmentService.java
├── controller
│   ├── InvestorController.java
│   ├── PortfolioController.java
│   ├── AssetController.java
│   └── InvestmentController.java
├── mapper
│   ├── InvestorMapper.java
│   ├── PortfolioMapper.java
│   ├── AssetMapper.java
│   └── InvestmentMapper.java
├── factory
│   └── AssetFactory.java
└── exception
    ├── GlobalExceptionHandler.java
    └── ErrorResponse.java
```

---

## Regras de negócio

- Investidor deve ter mais de 18 anos
- CPF deve ter exatamente 11 dígitos
- Nome não pode conter números ou símbolos
- Aporte deve ser maior que zero
- Tipo de ativo define quais campos são obrigatórios (ticker para STOCK, maturityDate e interestRate para FIXED_INCOME, symbol e network para CRYPTO)

---

## Endpoints

### Investors
| Método | URL | Descrição |
|--------|-----|-----------|
| POST | /api/v1/investors | Cadastra um investidor |
| GET | /api/v1/investors | Lista todos os investidores |
| GET | /api/v1/investors/{id} | Busca investidor por ID |
| PUT | /api/v1/investors/riskProfile/{id} | Atualiza perfil de risco |
| DELETE | /api/v1/investors/{id} | Remove um investidor |

### Portfolios
| Método | URL | Descrição |
|--------|-----|-----------|
| POST | /api/v1/portfolios | Cria uma carteira |
| GET | /api/v1/portfolios | Lista todas as carteiras |
| GET | /api/v1/portfolios/{id} | Busca carteira por ID |
| DELETE | /api/v1/portfolios/{id} | Remove uma carteira |

### Assets
| Método | URL | Descrição |
|--------|-----|-----------|
| POST | /api/v1/assets | Cadastra um ativo |
| GET | /api/v1/assets | Lista todos os ativos |
| GET | /api/v1/assets/{id} | Busca ativo por ID |
| DELETE | /api/v1/assets/{id} | Remove um ativo |

### Investments
| Método | URL | Descrição |
|--------|-----|-----------|
| POST | /api/v1/investments | Registra um aporte |
| GET | /api/v1/investments | Lista todos os aportes |
| GET | /api/v1/investments/{id} | Busca aporte por ID |
| DELETE | /api/v1/investments/{id} | Remove um aporte |

---

## Exemplos de uso

**Cadastrar um investidor:**
```json
POST /api/v1/investors

{
  "name": "Murilo Silva",
  "email": "murilo@email.com",
  "cpf": "12345678901",
  "birthDate": "2000-01-15",
  "riskProfile": "MODERATE"
}
```

**Criar um ativo do tipo STOCK:**
```json
POST /api/v1/assets

{
  "name": "Petrobras",
  "price": 38.50,
  "type": "STOCK",
  "ticker": "PETR4",
  "exchange": "B3"
}
```

**Registrar um aporte:**
```json
POST /api/v1/investments

{
  "portfolioId": "uuid-do-portfolio",
  "assetId": "uuid-do-ativo",
  "amount": 1000.00
}
```

**Resposta de erro estruturada:**
```json
{
  "timestamp": "2026-04-10T22:00:00",
  "status": 400,
  "message": "Cpf investor must be 11 digits long",
  "path": "/api/v1/investors"
}
```

---

## Como rodar localmente

### Pré-requisitos
- Java 21
- Maven
- PostgreSQL rodando localmente

### Configuração

1. Crie o banco de dados:
```sql
CREATE DATABASE investment_manager;
```

2. Configure a variável de ambiente com sua senha do PostgreSQL:
```
DB_PASSWORD=sua_senha
```

3. No IntelliJ: `Run > Edit Configurations > Environment Variables` — adicione `DB_PASSWORD`.

4. O `application.properties` já está configurado para usar a variável:
```properties
spring.datasource.password=${DB_PASSWORD}
```

### Rodando

```bash
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

---

## Stack

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Bean Validation
- PostgreSQL
- Maven
- Spring Boot DevTools

---

## O que vem a seguir

O próximo projeto vai adicionar autenticação JWT e autorização por roles, o sistema de investimentos v2.

---

## Sobre o estudo

Estudo de forma autodidata e progressiva. Cada projeto repete e evolui o anterior, adicionando uma camada nova em cima do que já foi consolidado. O objetivo não é avançar rápido — é entender de verdade antes de seguir.

Este projeto foi estruturado com apoio de IA como suporte ao processo de aprendizado e organização, sempre baseado nas minhas próprias decisões, implementações e compreensão dos conceitos aplicados.

---

## Autor

Murilo Vinicius Alves Melo  
GitHub: github.com/murilo-melodev  
LinkedIn: linkedin.com/in/murilovinicius-devmelo