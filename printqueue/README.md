# 🖨️ 3D Print Queue API

API REST desenvolvida para gerenciamento de filas de impressão 3D, com controle de concorrência e persistência de dados.

O projeto simula um ambiente onde múltiplos usuários enviam arquivos para impressão, mas existe uma regra de negócio estrita: **apenas uma impressão pode ocorrer por vez**.

## 🚀 Tecnologias Utilizadas

* **Java 21** (LTS)
* **Spring Boot 3** (Web, Validation, Data JPA)
* **H2 Database** (Banco de dados em memória para desenvolvimento)
* **Lombok** (Redução de boilerplate code)
* **Maven** (Gerenciamento de dependências)
* **Swagger / OpenAPI** (Documentação viva da API)

## ⚙️ Funcionalidades

- [x] **Cadastro de Trabalhos:** Validação de dados (nome não vazio, tempo positivo).
- [x] **Listagem de Fila:** Visualização de trabalhos pendentes e todos os trabalhos.
- [x] **Controle de Estado:** Gerenciamento de status (PENDENTE, IMPRIMINDO, CONCLUIDO).
- [x] **Mutex Lógico:** Impede que dois trabalhos sejam iniciados simultaneamente (Retorna HTTP 409 Conflict).
- [x] **Persistência:** Dados salvos em banco relacional (H2).

## 🛠️ Como Executar

### Pré-requisitos
* Java 21 instalado.
* Maven (opcional, pois o projeto inclui o wrapper `mvnw`).

### Passos
1.  Clone o repositório:
    ```bash
    git clone [https://github.com/SEU-USUARIO/printqueue-api.git](https://github.com/SEU-USUARIO/printqueue-api.git)
    ```
2.  Entre na pasta:
    ```bash
    cd printqueue-api
    ```
3.  Execute a aplicação:
    ```bash
    ./mvnw spring-boot:run
    ```

## 📚 Documentação da API (Swagger)

Com a aplicação rodando, acesse a interface visual para testar os endpoints:
👉 **http://localhost:8080/swagger-ui.html**

### Endpoints Principais

| Método | URL | Descrição |
| :--- | :--- | :--- |
| `POST` | `/jobs` | Cria um novo trabalho de impressão. |
| `GET` | `/jobs` | Lista todos os trabalhos cadastrados. |
| `GET` | `/jobs/queue` | Lista apenas os trabalhos pendentes. |
| `PATCH` | `/jobs/{id}/start` | Inicia a impressão (Trava a fila). |

## 🗄️ Banco de Dados (H2 Console)

Para inspecionar as tabelas diretamente:
* **URL:** `http://localhost:8080/h2-console`
* **JDBC URL:** `jdbc:h2:mem:testdb`
* **User:** `sa`
* **Password:** (vazio)

---
Desenvolvido por **Victor Thiago Barbosa** 