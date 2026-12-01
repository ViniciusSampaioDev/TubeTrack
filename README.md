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


## Como executar o projeto

### Pré-requisitos

- Java JDK 25 instalado.
- Git instalado.
- Conexão com a internet para o download inicial das dependências.
- Navegador web.

O projeto foi desenvolvido e testado utilizando Java 25.0.2 LTS e Gradle 9.8.2.

Não é necessário instalar o Gradle separadamente, pois o projeto utiliza o Gradle Wrapper.

### 1. Clonar o repositório

```bash
git clone https://github.com/ViniciusSampaioDev/TubeTrack.git
cd TubeTrack
```

### 2. Verificar a instalação do Java

```bash
java -version
```

### 3. Executar a aplicação

No Windows (PowerShell):

```powershell
.\gradlew.bat bootRun
```

No Linux ou macOS:

```bash
chmod +x gradlew
./gradlew bootRun
```

Na primeira execução, aguarde o download das dependências e a inicialização do servidor Spring Boot.

### 4. Acessar a aplicação

Após a inicialização do servidor, abra o navegador e acesse:

http://localhost:8080

A interface web será disponibilizada automaticamente, sem necessidade de executar o front-end separadamente.

### Execução alternativa pelo IntelliJ IDEA

1. Abra o IntelliJ IDEA.
2. Selecione a opção Open.
3. Abra a pasta do projeto clonado.
4. Configure o JDK 25.
5. Aguarde a sincronização do Gradle.
6. Execute a classe principal da aplicação Spring Boot.
7. Acesse http://localhost:8080 no navegador.

### Observações

- Não é necessário configurar um banco de dados.
- Não é necessário utilizar Postman.
- Os registros são armazenados temporariamente em memória.
- Ao reiniciar a aplicação, os registros cadastrados serão perdidos.
- Caso a porta 8080 esteja ocupada, encerre a aplicação que estiver utilizando essa porta antes de iniciar o TubeTrack.
- Para encerrar o servidor pelo terminal, pressione Ctrl + C.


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