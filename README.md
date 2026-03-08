# Ports and Adapters Architecture Documentation

## Sobre o Projeto
Este projeto é uma implementação do padrão de arquitetura Ports and Adapters, também conhecido como Arquitetura Hexagonal. A proposta é facilitar a separação das preocupações entre a lógica de negócios e as interfaces externas, promovendo assim maior testabilidade e manutenibilidade do código.

## Objetivos
Os principais objetivos deste projeto são: 
- Prover uma compreensão clara sobre a arquitetura Ports and Adapters.
- Demonstrar como aplicar este padrão em projetos Java.
- Facilitar a adaptação de diferentes tecnologias mantendo a lógica de negócio intacta.

## Arquitetura
A arquitetura é composta por diversas camadas: 
- **Camada de Domínio**: contém a lógica de negócios central.
- **Adapters**: componentes que interagem com sistemas externos (ex: interfaces web, bancos de dados).
- **Ports**: interfaces que definem a comunicação entre a lógica de negócios e os Adapters. 

## Tecnologias
- Java 17
- Spring Boot
- Maven
- JUnit
- Mockito

## Como Começar
1. Clone o repositório:
   ```bash
   git clone https://github.com/IarleySouza/ports-and-adapters-java.git
   cd ports-and-adapters-java
   ```
2. Instale as dependências:
   ```bash
   mvn install
   ```
3. Execute a aplicação:
   ```bash
   mvn spring-boot:run
   ```

## Estrutura de Diretórios
```
ports-and-adapters-java/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── exemplo/
│   │   │           ├── adapters/
│   │   │           ├── application/
│   │   │           ├── domain/
│   │   │           └── ports/
│   │   └── resources/
│   └── test/
└── pom.xml
```

## Fluxo de Dados
O fluxo de dados na aplicação é guiado por requisições que passam pelas ports, que são implementadas pelos adapters, permitindo a aplicação realizar diversas operações sem depender de implementação específica.

## Benefícios
- **Testabilidade**: A separação de preocupações facilita testes isolados.
- **Flexibilidade**: Múltiplos adapters podem ser implementados para a mesma lógica de negócios.
- **Manutenibilidade**: Mudanças em um adapter não afetam a lógica de negócio.

## Conceitos-Chave
- **Port**: Interfaces que permitem a comunicação entre diferentes partes da aplicação.
- **Adapter**: Implementações específicas que atendem às interfaces definidas pelas ports.

## Testes
Os testes são realizados utilizando JUnit e Mockito, garantindo que cada componente funcione conforme esperado, e que a lógica de negócios é testada de forma isolada.

## Contribuindo
Contribuições são bem-vindas! Sinta-se à vontade para abrir um Pull Request ou um Issue para discutir melhorias e novos recursos.

## Referências
- [Introdução à Arquitetura Hexagonal](https://martinfowler.com/tags/hexagonal.html)
- [Ports and Adapters (Hexagonal) Architecture](https://blog.8thlight.com/uncle-bob/2013/11/11/the-clean-architecture.html)

## Licença
Este projeto está licenciado sob a MIT License - veja o arquivo [LICENSE](LICENSE) para detalhes.

## Autor
Iarley Souza

## Suporte
Para perguntas ou suporte, entre em contato através do e-mail: iarleysouza@example.com