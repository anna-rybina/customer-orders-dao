# Customer Orders DAO

Spring Boot приложение с реализацией DAO (Data Access Object) слоя для работы с базой данных.

## Технологии
- Java 17
- Spring Boot 4.0.0
- Spring JDBC (Data Access Object)
- PostgreSQL 15
- Docker

## Запуск приложения

### 1. Запуск PostgreSQL в Docker
```bash
docker run --name postgres-dao -e POSTGRES_PASSWORD=password -p 5432:5432 -d postgres:15
```
### 2. Запуск Spring Boot приложения
```bash
   mvn spring-boot:run
```
### 3. Проверка работы

#### Откройте в браузере:

    http://localhost:8080/products/fetch-product?name=Alexey

    http://localhost:8080/products/fetch-product?name=Ivan

    http://localhost:8080/products/fetch-product?name=Maria

#### Примеры запросов

- **GET** /products/fetch-product?name=Alexey

**Ответ**: ["Laptop","Tablet","Keyboard"]

- **GET** /products/fetch-product?name=Ivan  

**Ответ**: ["Smartphone"]

- **GET** /products/fetch-product?name=Maria

**Ответ**: ["Monitor"]

##  Структура проекта
```text
src/main/java/com/github/annarybina/customerorders/
├── CustomerOrdersDaoApplication.java    # Главный класс
├── config/DatabaseConfig.java           # Конфигурация JDBC
├── controller/ProductController.java    # REST контроллер
├── repository/OrderRepository.java      # DAO слой
└── service/ProductService.java          # Сервисный слой
```
## Файлы конфигурации
- schema.sql - создание таблиц и тестовые данные
- find_product_by_name.sql - SQL запрос с именованным параметром
- application.yaml - настройки приложения



## Функциональность
✅ Spring Boot с spring-boot-starter-jdbc и spring-boot-starter-web

✅ Автоматическое создание таблиц через schema.sql

✅ SQL запрос с именованным параметром :name

✅ DAO слой с использованием NamedParameterJdbcTemplate

✅ REST endpoint /products/fetch-product

✅ Работа с PostgreSQL через Docker

