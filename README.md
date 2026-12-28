# Microsserviços com Spring Cloud

Projeto de estudo de arquitetura de microsserviços com **Java 21**, **Spring Boot** e **Spring Cloud**, reunindo serviços independentes que se registram e se comunicam por meio de um API Gateway e de um servidor de descoberta (Eureka), com configuração centralizada.

> Este é um projeto de aprendizado, desenvolvido para praticar conceitos de sistemas distribuídos no ecossistema Spring.

## Serviços

| Módulo | Responsabilidade |
|---|---|
| `config-service` | Configuração centralizada dos serviços (Spring Cloud Config Server) |
| `eureka-service` | Registro e descoberta de serviços (Netflix Eureka) |
| `gateway-service` | Ponto de entrada único das requisições (Spring Cloud Gateway) |
| `controle-de-pessoas` | Cadastro e controle de pessoas, com segurança JWT e envio de e-mails |
| `controle-animais-ms` | Cadastro e controle de animais |
| `controle-produtos-ms` | Cadastro e controle de produtos |
| `arquitetura` | Documentação e diagramas da arquitetura |

## Tecnologias

- **Java 21** e **Spring Boot**
- **Spring Cloud**: Config Server, Netflix Eureka, Gateway e OpenFeign (comunicação entre serviços)
- **Spring Security + JWT** (autenticação stateless)
- **Spring Data JPA / Hibernate** com **PostgreSQL**
- **Bean Validation** e **Spring Mail** (SMTP)
- **Maven** como ferramenta de build

## Como executar localmente

Pré-requisitos: **JDK 21**, **Maven** e **PostgreSQL** em execução.

1. Clone o repositório:
   ```bash
   git clone https://github.com/Adrielbarr0s/Spring-cloud-microservices-architecture.git
   ```
2. Configure as credenciais do banco de dados e demais variáveis nos arquivos de configuração de cada serviço (ou no `config-service`).
3. Suba os serviços nesta ordem, cada um em um terminal:
   ```bash
   cd config-service && ./mvnw spring-boot:run
   cd eureka-service && ./mvnw spring-boot:run
   cd controle-de-pessoas && ./mvnw spring-boot:run
   cd controle-animais-ms && ./mvnw spring-boot:run
   cd controle-produtos-ms && ./mvnw spring-boot:run
   cd gateway-service && ./mvnw spring-boot:run
   ```
4. Com todos no ar, os serviços aparecem registrados no painel do Eureka e as requisições entram pelo Gateway.

## O que pratiquei neste projeto

- Separação de responsabilidades em serviços independentes
- Descoberta de serviços e roteamento via Gateway
- Configuração externa centralizada
- Comunicação entre serviços com OpenFeign
- Autenticação com JWT e persistência com JPA/PostgreSQL

---

Feito por [Adriel Barros](https://github.com/Adrielbarr0s) · [Portfólio](https://adrielbarros.vercel.app) · [LinkedIn](https://www.linkedin.com/in/adrielbarros-dev)
