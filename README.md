# LeiloesTDSat

## Sobre o projeto

O **LeiloesTDSat** é um sistema desktop desenvolvido em Java para auxiliar nas rotinas de uma casa de leilões. A aplicação possui telas gráficas para cadastro e listagem de produtos, permitindo registrar itens com nome, valor e status de venda, além de consultar os produtos armazenados em um banco de dados MySQL.

O projeto utiliza uma estrutura simples baseada em camadas, com classes de interface gráfica (Swing), classes DAO para acesso ao banco e DTO para representação dos dados. A conexão com o banco de dados é feita via JDBC.

## Tecnologias utilizadas

- **Java** (interface gráfica com Swing)
- **MySQL** (banco de dados `uc11`, tabela `produtos`)
- **JDBC / MySQL Connector/J** (drivers `mysql-connector-java-5.1.47.jar` e `mysql-connector-java-8.0.21.jar`)
- **NetBeans IDE / Apache Ant** (build e execução do projeto)

## Estrutura do projeto

```
LeiloesTDSat/
├── src/
│   ├── cadastroVIEW.java   # Tela de cadastro de produtos
│   ├── listagemVIEW.java   # Tela de listagem e venda de produtos
│   ├── ProdutosDAO.java    # Acesso aos dados dos produtos
│   ├── ProdutosDTO.java    # Objeto de transferência de dados
│   └── conectaDAO.java     # Conexão com o banco MySQL
├── lib/                    # Drivers JDBC do MySQL
├── nbproject/              # Configurações do projeto NetBeans
├── build.xml               # Script de build do Ant
└── manifest.mf             # Manifesto do projeto
```

## Banco de dados

O sistema utiliza o banco de dados `uc11`, que contém a tabela `produtos` com os campos `id`, `nome`, `valor` e `status`. O script de criação e carga inicial do banco está disponível no arquivo `uc11.sql`.

## Como executar

1. Importe o script `uc11.sql` em um servidor MySQL, criando o banco `uc11`.
2. Verifique as credenciais de conexão em `src/conectaDAO.java`.
3. Abra o projeto no NetBeans (ou compile com Apache Ant) e execute a classe `cadastroVIEW`.
