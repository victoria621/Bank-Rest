# Система управления банковскими картами

REST API для управления банковскими картами с JWT-аутентификацией.

---

# О проекте

Система позволяет пользователям создавать карты, просматривать их, блокировать и делать переводы между своими картами. Администратор имеет полный контроль над пользователями и картами.

---

# Технологии

- Java 17
- Spring Boot 3.1.5
- Spring Security + JWT
- Spring Data JPA
- PostgreSQL
- Liquibase
- Docker
- MapStruct
- Lombok
- Swagger (OpenAPI)

---

# Инструкция по запуску

## Способ 1: Через Docker 

```bash
docker-compose up -d
```

После запуска:
- Приложение: `http://localhost:8080/api`
- Swagger: `http://localhost:8080/api/swagger-ui.html`

Остановить:
```bash
docker-compose down
```

## Способ 2: Локальный запуск

1. Установи PostgreSQL

2. Создай базу данных:
```sql
CREATE DATABASE bank_db;
CREATE USER bank_user WITH PASSWORD 'bank_pass';
GRANT ALL PRIVILEGES ON DATABASE bank_db TO bank_user;
```

3. Собери и запусти:
```bash
mvn clean install
mvn spring-boot:run
```

---

# Документация API

Swagger UI:  
`http://localhost:8080/api/swagger-ui.html`

OpenAPI YAML:  
`http://localhost:8080/api/api-docs.yaml`

---

# Роли

- **USER** — создание карт, просмотр своих карт, блокировка, переводы, баланс
- **ADMIN** — всё то же + управление пользователями и картами

---

# Что реализовано

- Регистрация и аутентификация (JWT)
- Разграничение ролей: USER и ADMIN
- CRUD для карт
- Переводы между своими картами
- Фильтрация и пагинация
- Шифрование данных
- Валидация и обработка ошибок
- Docker + Liquibase
- Swagger документация

---

## Основные эндпоинты

**Регистрация и вход**
- `POST /api/auth/register` — регистрация нового пользователя
- `POST /api/auth/login` — вход в систему

**Карты**
- `POST /api/cards/me` — создать новую карту
- `GET /api/cards/me` — получить список своих карт
- `PATCH /api/cards/me/{cardId}/block` — заблокировать карту
- `GET /api/cards/me/{cardId}/balance` — посмотреть баланс карты

**Переводы**
- `POST /api/transfers` — перевод между своими картами

**Администрирование**
- `GET /api/admin/users` — список всех пользователей
- `GET /api/cards/admin/all` — список всех карт

Полная документация в Swagger.

---

# Тесты

```bash
mvn test
```

---

# Удаление временных файлов

Перед финальной сборкой удали временные README файлы из папок:

```bash
find . -name "README.md" -not -path "./README.md" -delete
```
