# Loja Web com Banco de Dados

Projeto didático da disciplina Programação para Web I. A aplicação utiliza Java EE 8, Servlet 4.0, JSP, JSTL, Maven, JDBC e PostgreSQL. O carrinho permanece na sessão HTTP; o catálogo de produtos é consultado no PostgreSQL.

## Requisitos
- JDK 11 ou superior
- Maven 3.8 ou superior
- Apache Tomcat 9
- PostgreSQL 12 ou superior

## Banco de dados
Execute o script `database/schema.sql` no cliente `psql` como usuário com permissão para criar banco:

```bash
psql -U postgres -f database/schema.sql
```

Por padrão, a aplicação conecta em `jdbc:postgresql://localhost:5432/loja_web`, usuário `postgres`, senha `postgres`. Ajuste antes de iniciar o Tomcat usando as variáveis de ambiente `DB_URL`, `DB_USER` e `DB_PASSWORD`.

## Compilar
Na pasta do projeto:

```bash
mvn clean package
```

O arquivo WAR será gerado em `target/loja-web-banco-de-dados.war`. Copie-o para `webapps` do Tomcat 9 e inicie o servidor. Acesse `http://localhost:8080/loja-web-banco-de-dados/`.

## Funcionalidades
- Listagem de produtos consultados no PostgreSQL por JDBC e PreparedStatement.
- Inclusão de produtos no carrinho armazenado na sessão HTTP.
- Visualização, remoção e limpeza do carrinho.

## Observação
O banco deve estar iniciado e acessível antes de abrir a página de produtos. Não coloque senhas reais no repositório; use variáveis de ambiente.
