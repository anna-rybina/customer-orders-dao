# Customer Orders Application with Hibernate

Spring Boot приложение для управления заказами клиентов с использованием JPA/Hibernate.

## Описание

Приложение переписано с JDBC на JPA/Hibernate. Реализованы Entity для таблиц, репозитории с EntityManager, настроена работа с PostgreSQL через Hibernate.

## Технологии

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA / Hibernate 6.3
- PostgreSQL 15
- Docker & Docker Compose

## Структура проекта
```
src/
├── main/
│ ├── java/com/github/annarybina/customerorders/
│ │ ├── entity/
│ │ │ ├── Customer.java # Сущность клиента (OneToMany)
│ │ │ └── Order.java # Сущность заказа (ManyToOne)
│ │ ├── repository/
│ │ │ ├── OrderRepository.java # Репозиторий с EntityManager
│ │ │ └── CustomerRepository.java # Дополнительный репозиторий
│ │ ├── service/
│ │ │ └── ProductService.java # Бизнес-логика
│ │ ├── controller/
│ │ │ └── ProductController.java # REST контроллер
│ │ ├── config/
│ │ │ └── DataInitializer.java # Инициализация тестовых данных
│ │ └── CustomerOrdersDaoApplication.java
│ └── resources/
│ └── application.yaml # Конфигурация
docker-compose.yml # Конфигурация PostgreSQL
```


## Отношения Entity

- **Customer** → **Order**: `@OneToMany` (один клиент - много заказов)
- **Order** → **Customer**: `@ManyToOne` (много заказов - одному клиенту)

## API Endpoints
`GET /products/fetch-product?name={customerName}`

Возвращает список товаров, заказанных клиентом с указанным именем.

Пример: `GET /products/fetch-product?name=Alexey`
```json
["Laptop", "Tablet", "Keyboard"]
```
## Запуск приложения
1. Запуск базы данных (Docker)
```bash
docker-compose up -d
```
2. Запуск приложения
```bash
mvn spring-boot:run
```
Или через IDE: запусти CustomerOrdersDaoApplication

3. Проверка работы
```bash
curl "http://localhost:8080/products/fetch-product?name=Alexey"
```
## Конфигурация
#### База данных
- PostgreSQL 15 в Docker контейнере

- Порт: 5432

- БД: postgres

- Пользователь: postgres

- Пароль: password

#### Hibernate
- DDL strategy: create-drop (для разработки)

- SQL logging: enabled

- Диалект: PostgreSQL

## Особенности реализации
1. Полный переход на JPA: вместо JDBC Template используется EntityManager

2. Автоматическое создание схемы: Hibernate управляет созданием таблиц

3. Инициализация данных: через DataInitializer при старте приложения

4. JPQL запросы: вместо нативных SQL в репозиториях

## Тестовые данные
При запуске автоматически создаются:

- 4 клиента (Alexey Ivanov, Ivan Petrov, Maria Sidorova, Alexey Smirnov)

- 5 заказов на различные товары

## Миграции
Для перехода на продакшен рекомендуется:

1. Изменить ddl-auto на validate или none

2. Использовать Flyway/Liquibase для миграций схемы

