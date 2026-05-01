# job4j_url_shortcut

## О проекте

`job4j_url_shortcut` — это REST-сервис для сокращения ссылок.  
Приложение позволяет регистрировать сайты в системе, выдавать им логин и пароль, выполнять авторизацию через JWT и создавать короткие ссылки для длинных URL.  
Также сервис поддерживает переадресацию по короткому коду и сбор статистики по количеству переходов.  
Проект показывает работу с REST API, Spring Security, JWT, базой данных и миграциями Liquibase.

## Стек технологий

- Java 21
- Spring Boot 3.5.11
- Spring Web
- Spring Data JPA
- Spring Security
- JWT (`jjwt` 0.11.5)
- Hibernate ORM 6.6.42.Final
- PostgreSQL 17
- Liquibase 4.31.1
- Maven
- JUnit 5
- Mockito
- Swagger / OpenAPI (`springdoc-openapi` 2.8.4)

## Требования к окружению

Для запуска проекта должны быть установлены:

- Java 21
- Maven 3.9+
- PostgreSQL 17
- Git
