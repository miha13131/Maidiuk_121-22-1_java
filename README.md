# Application — Лабораторна робота (Spring Boot REST)

Проєкт реалізує повноцінний клієнт-серверний застосунок на **Java 17 + Spring Boot 3** з бізнес-логікою керування стартап-командами:
- користувачі (учасники команди),
- проєкти,
- задачі.

## Технології
- **Backend:** Spring Boot 3.3, Spring Web, Spring Data JPA, Validation
- **Database:** H2 (in-memory), JPA/Hibernate
- **Frontend:** Thymeleaf (серверний рендер сторінки Dashboard)
- **Data Processing:** імпорт зовнішніх даних через REST API (JSONPlaceholder `/todos`) з використанням `RestTemplate` і Jackson

## Виконані вимоги лабораторної

### A. Серверна частина (REST API)
- Реалізовані контролери:
  - `UserController`
  - `ProjectController`
  - `TaskController`
  - `ImportController` (імпорт даних із зовнішнього API)
- Підтримані CRUD-операції для всіх основних сутностей.
- Для передачі даних використані DTO (`UserDto`, `ProjectDto`, `TaskDto`).

### B. Робота з даними (Database + Parser/API)
- Реалізовано 3 пов'язані таблиці:
  - `app_users` (1) → `projects` (N)
  - `projects` (1) → `tasks` (N)
- Реалізовано модуль збору даних із зовнішнього JSON API:
  - `POST /api/import/project/{projectId}/todos?limit=5`
  - імпортує todo-записи як локальні задачі.

## Основні endpoint-и

### Users
- `POST /api/users`
- `GET /api/users`
- `GET /api/users/{id}`
- `PUT /api/users/{id}`
- `DELETE /api/users/{id}`

### Projects
- `POST /api/projects`
- `GET /api/projects`
- `GET /api/projects?ownerId={ownerId}`
- `GET /api/projects/{id}`
- `PUT /api/projects/{id}`
- `DELETE /api/projects/{id}`

### Tasks
- `POST /api/tasks`
- `GET /api/tasks`
- `GET /api/tasks?projectId={projectId}`
- `GET /api/tasks/{id}`
- `PUT /api/tasks/{id}`
- `DELETE /api/tasks/{id}`

### External Import
- `POST /api/import/project/{projectId}/todos?limit=5`

## Запуск
```bash
mvn spring-boot:run
```

Після старту:
- Dashboard (Thymeleaf): `http://localhost:8080/`
- H2 Console: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:application`
  - user: `sa`
  - password: *(empty)*

## Приклад створення користувача
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "Mykhailo Product",
    "email": "mykhailo@application.local"
  }'
```

