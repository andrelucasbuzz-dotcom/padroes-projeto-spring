# API de Pedidos - Padrões de Projeto com Java e Spring Boot

Projeto desenvolvido para o desafio de Padrões de Projeto, demonstrando a aplicação prática dos padrões **Singleton**, **Strategy** e **Facade** em uma API REST construída com Spring Boot.

## Padrões Aplicados

- **Singleton:** Gerenciado nativamente pelo contêiner de Inversão de Controle (IoC) do Spring nos componentes anotados com `@Service`, `@Repository`, `@Component` e `@RestController`.
- **Strategy:** Implementado na interface `FreteStrategy` e suas variantes (`FreteEconomicoStrategy`, `FreteExpressoStrategy`, `FreteRetiradaStrategy`), permitindo calcular o frete dinamicamente sem estruturas condicionais rígidas.
- **Facade:** Implementado na classe `PedidoService`, que centraliza e abstrai a integração com o banco de dados H2, a consulta externa de CEP via OpenFeign e a seleção da estratégia de frete.

## Tecnologias Utilizadas

- Java 17
- Spring Boot 3
- Spring Data JPA & H2 Database
- Spring Cloud OpenFeign (integração com ViaCEP)
- SpringDoc OpenAPI (Swagger UI)

## Como Executar

1. Clone o repositório e execute o projeto via Maven:
   ```bash
   mvn spring-boot:run
   ```
2. Acesse a documentação interativa no navegador:
   ```text
   http://localhost:8080/swagger-ui.html
   ```

## Exemplo de Requisição (`POST /pedidos`)

```json
{
  "cliente": "Maria Silva",
  "modalidadeFrete": "EXPRESSO",
  "valorProdutos": 200.0,
  "enderecoEntrega": {
    "cep": "01001000"
  }
}
```
