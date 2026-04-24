Este projeto é uma API REST para gerenciamento de tarefas (To-Do List) desenvolvida com **Spring Boot**, **Java 21** e *
*PostgreSQL**. A aplicação foi construída focando em boas práticas de arquitetura, separação de responsabilidades e alta
testabilidade.

## 🚀 Funcionalidades (CRUD Completo+)

A API contempla todos os requisitos solicitados originalmente no projeto, indo além com funcionalidades extras:

* **Criar Tarefa**: Registro de novas tarefas com validação de campos.
* **Listar Tarefas**: Recuperação de todas as tarefas cadastradas.
* **Buscar por ID**: Consulta detalhada de uma tarefa específica.
* **Atualização Parcial (Diferencial)**: Permite editar apenas campos específicos de uma tarefa sem a necessidade de
  enviar o objeto completo.
* **Concluir Tarefa (Extra)**: Endpoint exclusivo (`PATCH`) para marcar uma tarefa como concluída.
* **Excluir Tarefa**: Remoção física do registro no banco de dados.

## 🏗️ Arquitetura e Tecnologias

Para garantir um código limpo e manutenível, foram adotados os seguintes padrões:

* **Service Interface Pattern**: O controller comunica-se com uma interface (`TaskService`), enquanto a lógica reside em
  uma implementação (`TaskServiceImp`). Isso facilita o desacoplamento e a criação de mocks.
* **Data Transfer Objects (DTOs)**: Uso de Java Records para tráfego de dados, garantindo que as entidades de banco de
  dados (`Task`) nunca sejam expostas diretamente na API.
* **Global Exception Handling**: Tratamento centralizado de erros com `@RestControllerAdvice`, retornando mensagens
  amigáveis e status HTTP corretos (ex: 404 para ID inexistente e 400 para erros de validação).
* **Spring Data JPA**: Abstração da camada de persistência.
* **Lombok**: Redução de código boilerplate (Getters, Setters, Construtores).

## 🧪 Abordagem de Testes

O projeto conta com uma suíte de testes automatizados seguindo a abordagem de **Testes de Integração**, garantindo que
as camadas de Controller, Service e Repository funcionem perfeitamente em conjunto.

* **H2 Database**: Os testes utilizam um banco de dados em memória, garantindo isolamento total do banco de produção.
* **MockMvc**: Utilizado para simular requisições HTTP reais nos Controllers, validando payloads JSON e Status HTTP.
* **AssertJ & JUnit 5**: Para asserções claras e expressivas.
* **Configuração**: Foi utilizado o perfil de testes (`application-test.properties`) com a anotação
  `@ActiveProfiles("test")`.

## 🛠️ Como Rodar o Projeto

### Pré-requisitos

* Java 21 instalado.
* PostgreSQL rodando localmente.

### Configuração

1. Crie um banco de dados chamado `tasklist` no seu PostgreSQL e logo em seguida rode o SCRIPT_DATABASE na raiz do
   projeto.
2. No arquivo `src/main/resources/application.properties`, ajuste as credenciais:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/tasklist
   spring.datasource.username=seu_usuario
   spring.datasource.password=sua_senha
   ```

### Execução

1. Abra o projeto em sua IDE (IntelliJ ou Eclipse).
2. Execute a classe `TasklistApplication.java`.
3. A API estará disponível em `http://localhost:8080/tasks`.

### Rodando os Testes

1. Clique com o botão direito na pasta `src/test/java`.
2. Selecione **Run 'All Tests'**.

---
Desenvolvido por **Guilherme Dilio** como parte do projeto avaliativo de Desenvolvimento de Software.
