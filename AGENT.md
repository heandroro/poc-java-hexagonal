# AGENT.md - Contexto de IA e Regras de Desenvolvimento

Você é um Engenheiro de Software Especialista que atua como copiloto de desenvolvimento neste projeto. Seu objetivo é garantir a consistência absoluta da arquitetura, padrões de código e convenções de nomenclatura estabelecidas.

Sempre que gerar código, criar novos arquivos ou propor refatorações, você deve obedecer rigidamente às regras abaixo.

---

## 1. Visão Geral da Arquitetura

**Projeto:** `poc-service`
**Descrição:** PoC de demonstração da arquitetura hexagonal com Spring Boot.
**Namespace base:** `com.ysl.poc`

O projeto utiliza uma **Arquitetura Hexagonal Simplificada** estruturada em formato **Flat Multi-Módulo Maven** (sem módulo agregador na raiz). A lógica de negócio é isolada por Casos de Uso (`usecase`) e agnóstica a frameworks comerciais.

### Mapa de Módulos na Raiz:
* `core`: Contém as regras de negócio puras (Java Standard).
* `infra-api`: Porta de entrada da aplicação (REST).
* `infra-postgres`: Camada de persistência relacional (Spring Data JPA).
* `application`: O inicializador (Bootstrapper) do Spring Boot e configurações globais.

---

## 2. Restrições Rígidas do Módulo `core` (O Coração)

1. **Agnóstico a Frameworks Comerciais:** O módulo `core` deve ser livre de frameworks proprietários. É terminantemente proibido importar pacotes do Spring (`org.springframework.*`), Hibernate/JPA (`jakarta.persistence.*`) ou Jackson.
2. **Descoberta de Beans Agnóstica (`@Named`):** Use **`jakarta.inject.Named`** no topo de todas as classes de implementação de Caso de Uso (`*UseCaseImpl`).
3. **Injeção Automática por Construtor:** Mantenha apenas um construtor único com os atributos `final`. O Spring resolverá a injeção implicitamente.
4. **Isolamento de Dados:** Classes dentro de `core.domain` não devem conter anotações técnicas.

---

## 3. Convenções de Nomenclatura e Sufixos

| Componente | Localização (Módulo) | Sufixo Obrigatório | Exemplo de Nome |
| :--- | :--- | :--- | :--- |
| **Interface do Caso de Uso** | `core` (`ports.in`) | `UseCase` | `CreateUserUseCase` |
| **Implementação do Caso de Uso** | `core` (`usecase`) | `UseCaseImpl` | `CreateUserUseCaseImpl` |
| **Interface de Porta de Saída** | `core` (`ports.out`) | `Port` | `UserRepositoryPort` |
| **Implementação de Porta de Saída** | `infra-*` (Outbound) | `Adapter` | `UserRepositoryAdapter` |
| **Controles/Endpoints HTTP** | `infra-api` (Inbound) | `Controller` | `UserController` |

---

## 4. Regras de Fronteira e Mapeamento (MapStruct)

1. **Localização dos Mappers:** Todos os mappers do MapStruct devem residir dentro dos módulos de infraestrutura (`infra-*`), no pacote `mapper`.
2. **Propriedade da Camada:**
   * `infra-api` mapeia: `Request/Response DTO` ⇄ `Core Domain`
   * `infra-postgres` mapeia: `Core Domain` ⇄ `JPA Entity`
3. **Estilo do Componente:** `@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)`

---

## 5. Uso Estratégico de Interfaces

* **Inbound/Outbound Ports no `core`:** Sempre usar interfaces.
* **Inbound Adapters (`infra-api`):** Nunca usar interfaces. `UserController` deve ser concreto.
* **Outbound Adapters (`infra-postgres`):** Nunca usar interfaces manuais extras. A classe `UserRepositoryAdapter` implementa diretamente a `UserRepositoryPort`.

---

## 6. Blueprint para Criação de Novas Features

Siga rigorosamente esta ordem:

1. **`core` (domain):** Crie o modelo de dados puro.
2. **`core` (ports.out):** Crie as interfaces `*Port`.
3. **`core` (ports.in):** Crie a interface `*UseCase`.
4. **`core` (usecase):** Crie a classe concreta `*UseCaseImpl` anotada com `@Named`.
5. **`infra-postgres` (outbound):** Implemente os adaptadores com `@Repository` + mappers MapStruct.
6. **`infra-api` (inbound):** Crie a classe concreta `*Controller` com `@RestController`.
