# SSpringLab - Система учёта оружия

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.5-green?logo=spring&logoColor=white)
![Java](https://img.shields.io/badge/Java-17-orange?logo=java&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue?logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-26.1-blue?logo=docker&logoColor=white)

## Описание

SSpringLab - это RESTful API для системы учёта оружия, реализованная на Spring Boot с использованием PostgreSQL в качестве базы данных. Проект предназначен для управления пользователями и их оружием, обеспечивая безопасное хранение данных и удобный интерфейс для взаимодействия.

Система позволяет:
- Регистрировать и управлять пользователями
- Добавлять, редактировать и отслеживать оружие
- Хранить информацию о типе, калибре, серийном номере и статусе оружия
- Обеспечивать целостность данных через связи между пользователями и их оружием

## Технологии

- **Backend**: Spring Boot 3.4.5
- **Язык программирования**: Java 17
- **База данных**: PostgreSQL 15
- **Контейнеризация**: Docker & Docker Compose
- **API документация**: SpringDoc OpenAPI (Swagger UI)
- **Безопасность**: Хеширование паролей (SHA-256)
- **Валидация**: Spring Validation
- **Сборка**: Maven

## Архитектура

Проект использует классическую архитектуру Spring Boot с разделением на слои:

```
SSpringLab
├── controller        # REST контроллеры
├── dto               # Объекты передачи данных (DTO)
├── exceptions        # Кастомные исключения
├── handlers          # Обработчики исключений
├── models            # Модели JPA
├── repositories      # Репозитории Spring Data JDBC
├── services          # Бизнес-логика
└── utils             # Вспомогательные утилиты
```

## База данных

Система использует две основные таблицы:

### Таблица `users`
| Поле | Тип | Описание |
|------|-----|----------|
| user_id | BIGSERIAL | Уникальный идентификатор пользователя (PK) |
| username | VARCHAR(50) | Имя пользователя (уникальное) |
| password_hash | VARCHAR(255) | Хеш пароля (SHA-256) |
| created_at | TIMESTAMP | Дата создания записи |
| updated_at | TIMESTAMP | Дата последнего обновления |

### Таблица `weapons`
| Поле | Тип | Описание |
|------|-----|----------|
| weapon_id | BIGSERIAL | Уникальный идентификатор оружия (PK) |
| user_id | BIGINT | Идентификатор владельца (FK) |
| weapon_type | VARCHAR(100) | Тип оружия |
| serial_number | VARCHAR(50) | Серийный номер (уникальный) |
| caliber | VARCHAR(20) | Калибр |
| status | VARCHAR(50) | Статус (ACTIVE/DECOMMISSIONED) |
| notes | TEXT | Дополнительные заметки |
| created_at | TIMESTAMP | Дата создания записи |
| updated_at | TIMESTAMP | Дата последнего обновления |

Связь: Один пользователь может иметь множество единиц оружия (один-ко-многим).

## API Endpoints

### Пользователи
- `POST /api/users` - Создание нового пользователя
- `GET /api/users` - Получение всех пользователей
- `GET /api/users/{id}` - Получение пользователя по ID
- `PUT /api/users/{id}` - Обновление пользователя
- `DELETE /api/users/{id}` - Удаление пользователя

### Оружие
- `POST /api/weapons` - Добавление нового оружия
- `GET /api/weapons` - Получение всего оружия
- `GET /api/weapons/{id}` - Получение оружия по ID
- `PUT /api/weapons/{id}` - Обновление оружия
- `DELETE /api/weapons/{id}` - Удаление оружия
- `GET /api/weapons/user/{userId}` - Получение оружия по ID пользователя

### Документация API
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Настройка и запуск

### Требования
- Docker Desktop (или Docker Engine + Docker Compose)

### Запуск с помощью Docker Compose (рекомендуется)

1. Клонируйте репозиторий (если необходимо):
```bash
git clone https://github.com/username/SSpringLab.git
cd SSpringLab
```

2. Запустите приложение:
```bash
docker-compose up --build
```

### Альтернативный способ (локальная сборка)

1. Убедитесь, что у вас установлены Java 17 и Maven

2. Соберите проект:
```bash
mvn clean package
```

3. Запустите приложение:
```bash
java -jar target/SSpringLab-0.0.1-SNAPSHOT.jar
```

## Подтверждение работоспособности

Проект успешно протестирован и работает корректно на моем устройстве (Windows).

**Доказательство успешного запуска:**

```
[+] Running 4/4
 ✔ Network javalab2_2_app-network  Created
 ✔ Container postgres-db           Created
 ✔ Container spring-boot-app       Created

postgres-db  | database system is ready to accept connections
spring-boot-app  | HikariPool-1 - Start completed.
spring-boot-app  | Tomcat started on port 8080
spring-boot-app  | Started SSpringLabApplication in 17.189 seconds
```

Ключевые моменты:
- Успешное создание сети и контейнеров
- Корректная инициализация PostgreSQL с выполнением init.sql
- Успешная сборка и запуск Spring Boot приложения
- Установление соединения с базой данных через HikariCP
- Запуск Tomcat сервера на порту 8080
- Полная инициализация приложения

## Использование

После запуска приложение доступно по адресу: `http://localhost:8080`

### Примеры запросов

**Создание пользователя:**
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"username": "john_doe", "password": "secure_password"}'
```

**Добавление оружия:**
```bash
curl -X POST http://localhost:8080/api/weapons \
  -H "Content-Type: application/json" \
  -d '{"userId": 1, "weaponType": "Pistol", "serialNumber": "SN12345", "caliber": "9mm", "status": "ACTIVE"}'
```

**Получение всех оружий:**
```bash
curl http://localhost:8080/api/weapons
```

## Безопасность

- Пароли хешируются с использованием SHA-256 перед сохранением в базу данных
- Валидация входных данных через Spring Validation
- Обработка исключений через глобальный обработчик
- Уникальные ограничения на username и serial_number

## Автор

[Andrey Nikittsev](https://github.com/n3xxxt) - Разработчик проекта

