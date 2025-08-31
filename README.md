# Visão geral

O projeto demonstra como é possível realizar validação em cascata no Spring. Existe uma classe Cliente e uma classe de Telefone. A classe Cliente possui uma lista de telefones e a classe Telefone possui um Cliente.
A validação ocorre em cascata porque estamos inserindo um Telefone que possui um Cliente e estamos validando a partir do Telefone os atributos da classe Cliente.
Quando vamos criar um Cliente não passamos o id. No entanto, ao inserir um Telefone somos obrigados a dizer de qual Cliente é aquele telefone, então temos que obrigar apenas o atributo id do cliente e
não os demais atributos que são obrigatórios quando inserimos um Cliente, por exemplo, o nome e sobrenome do cliente.

## Tecnologias

- [Spring Boot](https://projects.spring.io/spring-boot)
  
## Pré-requisito

Antes de rodar a aplicação é preciso garantir que as seguintes dependências estejam corretamente instaladas:
```
Java 21
Maven 3.9.11
Spring Boot 3.5.5
```
