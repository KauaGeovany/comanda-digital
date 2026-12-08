# Bom e Fit — Comanda Digital

Sistema de comanda digital desenvolvido para o **Bom e Fit**, com foco na organização de pedidos e na gestão das operações de uma dark kitchen.

A proposta é reunir em uma única aplicação a experiência de compra do cliente e as ferramentas necessárias para administrar o negócio, desde o cardápio e os pedidos até o estoque, fornecedores e acompanhamento dos resultados.

## Acesse o sistema

- **Aplicação:** https://comanda-digital-b0u.pages.dev
- **API:** https://comanda-digital-plko.onrender.com/api
- **Documentação da API:** https://comanda-digital-plko.onrender.com/swagger-ui.html
- **Status da API:** https://comanda-digital-plko.onrender.com/api/health

O frontend e a API possuem ambientes publicados. A disponibilidade do ambiente não substitui a validação individual de todos os fluxos da aplicação.

## O que o sistema oferece

### Experiência do cliente
- Consulta ao cardápio e visualização dos detalhes dos pratos.
- Carrinho com controle de quantidades e observações por item.
- Cadastro e autenticação de clientes.
- Finalização de pedidos com fluxo de pagamento simulado.
- Acompanhamento e histórico de pedidos.

### Gestão do negócio
- Administração de categorias, pratos e fichas técnicas.
- Cálculo de custo por porção e indicador de food cost.
- Controle de ingredientes, saldos, entradas e perdas.
- Cadastro de fornecedores e comparação de preços.
- Registro e acompanhamento de compras.

### Operação e acompanhamento
- Painel de pedidos para acompanhamento da produção.
- Atualização das etapas do pedido.
- Indicadores de vendas, pedidos e desempenho.
- Alertas de estoque mínimo.
- Acesso organizado por perfil de usuário: administrador, gerente, cozinheiro e cliente.

> **Observação:** o checkout utiliza pagamento simulado. O projeto não possui integração com gateway de pagamento ou serviço externo de logística.

## Tecnologias utilizadas

O projeto utiliza uma arquitetura com frontend, API e banco de dados separados.

| Camada | Tecnologias |
|---|---|
| Frontend | Angular, TypeScript e Chart.js |
| Backend | Java 17 e Spring Boot |
| Banco de dados | MySQL 8.4 |
| Segurança | Spring Security e autenticação JWT |
| Persistência e versionamento | Spring Data JPA e Flyway |
| Documentação da API | Swagger / OpenAPI |
| Execução local | Docker Compose |

## Como executar localmente

### Opção 1 — Docker Compose

É necessário ter o Docker instalado e em execução.

1. Clone o repositório:
   ```bash
   git clone https://github.com/KauaGeovany/comanda-digital.git
   cd comanda-digital
   ```
2. Copie o arquivo `.env.example` para `.env` e configure os valores de ambiente, incluindo uma chave JWT própria.
3. Inicie os serviços:
   ```bash
   docker compose up --build
   ```

Após a inicialização:
- Frontend: http://localhost:4200
- API: http://localhost:8080/api
- Swagger: http://localhost:8080/swagger-ui.html

O banco utiliza um volume Docker para persistir os dados. **Atenção:** o comando `docker compose down -v` também remove esse volume e os dados armazenados nele.

### Opção 2 — Desenvolvimento separado

Para executar os componentes fora dos containers, tenha Node.js 24, Java 17 e uma instância MySQL 8.4 disponíveis.

1. Inicie o MySQL e configure as variáveis de ambiente utilizadas pela API, conforme o arquivo `.env.example`.
2. No diretório `backend`, inicie a API:
   ```bash
   # Linux / macOS
   ./mvnw spring-boot:run

   # Windows
   .\mvnw.cmd spring-boot:run
   ```
3. Na raiz do projeto, instale as dependências e inicie o frontend:
   ```bash
   npm ci
   npm start
   ```

O frontend ficará disponível em http://localhost:4200. A API utiliza as configurações de banco, autenticação e endereço do frontend definidas no ambiente Java.

## Testes

Os testes automatizados do backend podem ser executados a partir da pasta `backend`:

```bash
# Linux / macOS
./mvnw test

# Windows
.\mvnw.cmd test
```

## Estrutura do projeto

- `src/` — aplicação frontend.
- `backend/` — API e regras de negócio.
- `docs/` — documentação e materiais do projeto.
- `compose.yaml` — configuração para execução com Docker Compose.
- `PROJECT_CONTEXT.md` — visão técnica detalhada, requisitos, decisões e limitações conhecidas.

## Modelo de dados

O diagrama abaixo apresenta as principais entidades e seus relacionamentos no banco de dados.

![Diagrama entidade-relacionamento da Comanda Digital](docs/DER_Comanda_Digital.svg)

- [Arquivo Mermaid editável](docs/DER_Comanda_Digital.mmd)

## Documentação complementar

- [Roteiro do vídeo de apresentação](docs/ROTEIRO_VIDEO_PITCH.md)
- [Contexto técnico e acompanhamento dos requisitos](PROJECT_CONTEXT.md)

## Sobre o projeto

O Bom e Fit — Comanda Digital é um projeto acadêmico orientado pelo documento de requisitos SRS Comanda Digital v3.2. Seu desenvolvimento envolve conceitos de desenvolvimento web, integração entre sistemas, modelagem de dados, segurança, regras de negócio e organização de processos.

O objetivo é demonstrar uma solução integrada para apoiar a rotina de uma operação de alimentação, mantendo a experiência do cliente e a gestão interna em um mesmo sistema.
