# TubeTrack

Sistema web de rastreabilidade de tubos utilizados na fabricação de medidores de vazão ultrassônicos.

## Sobre o projeto

O TubeTrack foi desenvolvido como Projeto Integrador do curso de Análise e Desenvolvimento de Sistemas da Universidade Santo Amaro (UNISA).

O projeto surgiu a partir da observação de um processo industrial real, identificando a oportunidade de centralizar e organizar as informações de rastreabilidade dos tubos, sensores e placas eletrônicas.

## Interface da aplicação

![Interface do TubeTrack](docs/Tubetrack.png)


## Funcionalidades

- Cadastro de tubos.
- Cadastro e associação de sensores.
- Cadastro e associação de placas eletrônicas.
- Consulta de tubos pelo código de identificação.
- Listagem detalhada dos registros.
- Painel de indicadores atualizado dinamicamente.
- Identificação de tubos completos e incompletos.
- Validação das regras de negócio.
- Interface web responsiva.

## Tecnologias utilizadas

**Back-end**
- Java
- Spring Boot
- API REST
- Gradle

**Front-end**
- HTML5
- CSS3
- JavaScript
- Fetch API

**Ferramentas**
- IntelliJ IDEA
- Git e GitHub
- PowerShell

## Regras de negócio

- O código do tubo deve seguir o padrão `0000/AASS`, representando sequência, ano e semana.
- A sequência de identificação do tubo não pode ser duplicada.
- Cada tubo pode possuir até quatro sensores.
- As cores permitidas são preto, verde, azul e vermelho.
- Não são permitidos sensores com cores ou números de série duplicados no mesmo tubo.
- Os sensores de um mesmo tubo devem possuir o mesmo lote.
- Cada tubo pode possuir apenas uma placa eletrônica.
- Um tubo é considerado completo quando possui quatro sensores e uma placa eletrônica.

## Endpoints da API

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /tubos | Cadastrar tubo |
| GET | /tubos | Listar tubos |
| GET | /tubos/buscar?codigo= | Consultar tubo pelo código |
| POST | /sensores?codigo= | Cadastrar sensor |
| POST | /placas?codigo= | Cadastrar placa eletrônica |

## Como executar

1. Clone o repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Aguarde o carregamento das dependências do Gradle.
4. Execute a classe principal da aplicação Spring Boot.
5. Acesse `http://localhost:8080` no navegador.

## Testes

Foram realizados 16 testes manuais de regressão, abrangendo cadastros, validações, consultas e indicadores da interface. Todos foram aprovados.

## Limitações da versão atual

Os dados são armazenados temporariamente em memória e são perdidos quando a aplicação é reiniciada.

## Melhorias futuras

- Integração com PostgreSQL.
- Persistência com Spring Data JPA e Hibernate.
- Autenticação e controle de acesso.
- Edição e exclusão de registros.
- Exportação de relatórios.
- Testes automatizados.
- Disponibilização da aplicação em ambiente de produção.

## Autor

Vinicius Sampaio Fonseca

Estudante de Análise e Desenvolvimento de Sistemas.

Projeto desenvolvido para fins acadêmicos e de aprendizado em desenvolvimento web full stack.