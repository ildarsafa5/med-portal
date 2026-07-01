# MedPortal 

Веб-приложение для записи пациентов к врачам. Позволяет пациентам находить врачей по специализации, записываться на приём, а врачам — управлять расписанием и историей приёмов. Администраторы управляют справочником специализаций.

---

## Технологический стек

| Слой | Технология |
|---|---|
| Backend | Java 17, Spring Boot 3.5, Spring MVC, Spring Security |
| База данных | PostgreSQL + Spring Data JPA (Hibernate) |
| Кэширование | Redis (Spring Cache) |
| Шаблонизатор | FreeMarker (`.ftlh`) |
| Хранилище файлов | MinIO (S3-совместимое) |
| Email-уведомления | Mailjet API (асинхронно через OkHttp) |
| Маппинг DTO | MapStruct |
| Документация API | SpringDoc OpenAPI / Swagger UI |
| Сборка | Maven |

---

## Архитектура проекта

```
src/main/java/ru/itis/medportal/
├── api/                   # Интерфейсы REST-контроллеров (OpenAPI-аннотации)
│   ├── AppointmentApi.java
│   ├── DoctorApi.java
│   ├── FileApi.java
│   ├── PatientApi.java
│   ├── SpecializationApi.java
│   └── WorkingHourApi.java
├── config/                # Конфигурация приложения
│   ├── AsyncConfig.java           # Пул потоков для email-уведомлений
│   ├── CacheConfig.java           # Настройка Redis-кэша
│   ├── MinioConfig.java           # Подключение к MinIO
│   ├── MinioBucketInitializer.java
│   ├── WebConfig.java
│   └── property/MyMinioProperties.java
├── controller/
│   ├── rest/              # REST API (JSON)
│   │   ├── AppointmentRestController.java
│   │   ├── DoctorRestController.java
│   │   ├── FileRestController.java
│   │   ├── PatientRestController.java
│   │   ├── SpecializationRestController.java
│   │   └── WorkingHourRestController.java
│   ├── web/               # MVC-контроллеры (HTML-страницы)
│   │   ├── AdminController.java
│   │   ├── AppointmentController.java
│   │   ├── AuthController.java
│   │   ├── DoctorController.java
│   │   ├── MainController.java
│   │   ├── PatientController.java
│   │   └── WorkingHourController.java
│   └── handler/GlobalExceptionHandler.java
├── dto/
│   ├── request/           # Входящие DTO
│   └── response/          # Исходящие DTO
├── exception/             # Иерархия кастомных исключений
├── mapper/                # MapStruct-маппинг сущностей ↔ DTO
├── model/                 # JPA-сущности
│   ├── User.java          # Базовая сущность (JOINED inheritance)
│   ├── Doctor.java        # Наследует User
│   ├── Patient.java       # Наследует User
│   ├── Appointment.java
│   ├── Specialization.java
│   └── WorkingHour.java
├── repository/            # Spring Data JPA-репозитории
# MedPortal 🏥

Веб-приложение для записи пациентов к врачам. Позволяет пациентам находить врачей по специализации, записываться на приём, а врачам — управлять расписанием и историей приёмов. Администраторы управляют справочником специализаций.

---

## Технологический стек

| Слой | Технология |
|---|---|
| Backend | Java 17, Spring Boot 3.5, Spring MVC, Spring Security |
| База данных | PostgreSQL + Spring Data JPA (Hibernate) |
| Кэширование | Redis (Spring Cache) |
| Шаблонизатор | FreeMarker (`.ftlh`) |
| Хранилище файлов | MinIO (S3-совместимое) |
| Email-уведомления | Mailjet API (асинхронно через OkHttp) |
| Маппинг DTO | MapStruct |
| Документация API | SpringDoc OpenAPI / Swagger UI |
| Сборка | Maven |

---

## Архитектура проекта

```
src/main/java/ru/itis/medportal/
├── api/                   # Интерфейсы REST-контроллеров (OpenAPI-аннотации)
│   ├── AppointmentApi.java
│   ├── DoctorApi.java
│   ├── FileApi.java
│   ├── PatientApi.java
│   ├── SpecializationApi.java
│   └── WorkingHourApi.java
├── config/                # Конфигурация приложения
│   ├── AsyncConfig.java           # Пул потоков для email-уведомлений
│   ├── CacheConfig.java           # Настройка Redis-кэша
│   ├── MinioConfig.java           # Подключение к MinIO
│   ├── MinioBucketInitializer.java
│   ├── WebConfig.java
│   └── property/MyMinioProperties.java
├── controller/
│   ├── rest/              # REST API (JSON)
│   │   ├── AppointmentRestController.java
│   │   ├── DoctorRestController.java
│   │   ├── FileRestController.java
│   │   ├── PatientRestController.java
│   │   ├── SpecializationRestController.java
│   │   └── WorkingHourRestController.java
│   ├── web/               # MVC-контроллеры (HTML-страницы)
│   │   ├── AdminController.java
│   │   ├── AppointmentController.java
│   │   ├── AuthController.java
│   │   ├── DoctorController.java
│   │   ├── MainController.java
│   │   ├── PatientController.java
│   │   └── WorkingHourController.java
│   └── handler/GlobalExceptionHandler.java
├── dto/
│   ├── request/           # Входящие DTO
│   └── response/          # Исходящие DTO
├── exception/             # Иерархия кастомных исключений
├── mapper/                # MapStruct-маппинг сущностей ↔ DTO
├── model/                 # JPA-сущности
│   ├── User.java          # Базовая сущность (JOINED inheritance)
│   ├── Doctor.java        # Наследует User
│   ├── Patient.java       # Наследует User
│   ├── Appointment.java
│   ├── Specialization.java
│   └── WorkingHour.java
├── repository/            # Spring Data JPA-репозитории
├── security/
│   ├── config/
│   │   ├── WebSecurityConfig.java       # Правила доступа, form-login
│   │   ├── SecurityConfig.java
│   │   └── evaluator/CustomPermissionEvaluator.java
│   └── userdetails/BaseUserDetailsService.java
├── service/               # Бизнес-логика
│   ├── AppointmentService.java
│   ├── AuthService.java
│   ├── DoctorService.java
│   ├── PatientService.java
│   ├── SpecializationService.java
│   ├── MinioService.java
│   └── MailjetEmailService.java
└── MedPortalApplication.java

src/main/resources/
├── application.yml
├── static/
│   ├── css/main.css
│   └── js/               # Клиентский JavaScript
└── templates/            # FreeMarker-шаблоны
    ├── index.ftlh
    ├── login.ftlh
    ├── register.ftlh
    ├── doctors.ftlh
    ├── doctor-profile.ftlh
    ├── doctor-history.ftlh
    ├── patient-profile.ftlh
    ├── patient-history.ftlh
    ├── appointment-create.ftlh
    ├── working-hour.ftlh
    ├── admin.ftlh
    └── error/            # Страницы ошибок (400, 401, 403, 500)
```

---

## Модель данных

```
users (базовая таблица)
├── user_id, email, password, name, surname, created_at, role
│
├── doctors (JOINED: user_id → users.user_id)
│   ├── about_me, experience_years, price_per_visit_rub, online_consultations
│   ├── → doctor_specialization (M:N) → specializations
│   ├── → working_hours (1:N)
│   └── → appointments (1:N)
│
└── patients (JOINED: user_id → users.user_id)
    ├── date_of_birth, address, phone, insurance_number
    └── → appointments (1:N)

appointments
├── appointment_id, scheduled_time, created_at
├── complaints, recommendation, document_path
├── price_at_booking, status (PENDING/CONFIRMED/IN_PROGRESS/COMPLETED/CANCELLED)
├── → doctor_id
└── → patient_id

specializations
└── spec_id, name, description

working_hours
└── hour_id, doctor_id, day_of_week, start_time, end_time
```

**Роли пользователей:** `ROLE_PATIENT`, `ROLE_DOCTOR`, `ROLE_ADMIN`

├── security/
│   ├── config/
│   │   ├── WebSecurityConfig.java       # Правила доступа, form-login
│   │   ├── SecurityConfig.java
│   │   └── evaluator/CustomPermissionEvaluator.java
│   └── userdetails/BaseUserDetailsService.java
├── service/               # Бизнес-логика
│   ├── AppointmentService.java
│   ├── AuthService.java
│   ├── DoctorService.java
│   ├── PatientService.java
│   ├── SpecializationService.java
│   ├── MinioService.java
│   └── MailjetEmailService.java
└── MedPortalApplication.java

src/main/resources/
├── application.yml
├── static/
│   ├── css/main.css
│   └── js/               # Клиентский JavaScript
└── templates/            # FreeMarker-шаблоны
    ├── index.ftlh
    ├── login.ftlh
    ├── register.ftlh
    ├── doctors.ftlh
    ├── doctor-profile.ftlh
    ├── doctor-history.ftlh
    ├── patient-profile.ftlh
    ├── patient-history.ftlh
    ├── appointment-create.ftlh
    ├── working-hour.ftlh
    ├── admin.ftlh
    └── error/            # Страницы ошибок (400, 401, 403, 500)
```

---

## Модель данных

```
users (базовая таблица)
├── user_id, email, password, name, surname, created_at, role
│
├── doctors (JOINED: user_id → users.user_id)
│   ├── about_me, experience_years, price_per_visit_rub, online_consultations
│   ├── → doctor_specialization (M:N) → specializations
│   ├── → working_hours (1:N)
│   └── → appointments (1:N)
│
└── patients (JOINED: user_id → users.user_id)
    ├── date_of_birth, address, phone, insurance_number
    └── → appointments (1:N)

appointments
├── appointment_id, scheduled_time, created_at
├── complaints, recommendation, document_path
├── price_at_booking, status (PENDING/CONFIRMED/IN_PROGRESS/COMPLETED/CANCELLED)
├── → doctor_id
└── → patient_id

specializations
└── spec_id, name, description

working_hours
└── hour_id, doctor_id, day_of_week, start_time, end_time
```

**Роли пользователей:** `ROLE_PATIENT`, `ROLE_DOCTOR`, `ROLE_ADMIN`

---

## Требования

- **Java 17+**
- **Maven 3.8+**
- **PostgreSQL 14+**
- **Redis 7+**
- **MinIO** (или S3-совместимое хранилище)
- **Аккаунт Mailjet** (для email-уведомлений)

---

## Установка и запуск

### 1. Клонирование репозитория

```bash
git clone https://gitlab.com/ildarsafa5/med-portal.git
cd med-portal
```

### 2. Создание базы данных

```sql
CREATE DATABASE med_portal;
```

### 3. Запуск Redis

```bash
redis-server
```

### 4. Запуск MinIO

```bash
minio server /data --console-address ":9001"
```

### 5. Настройка переменных окружения

Создайте файл `.env` или задайте переменные окружения:

```env
DB_USERNAME=your_db_user
DB_PASSWORD=your_db_password

MAILJET_API_KEY=your_mailjet_api_key
MAILJET_API_SECRET=your_mailjet_api_secret
MAILJET_FROM_EMAIL=noreply@yourdomain.com

MINIO_ACCESS_KEY=your_minio_access_key
MINIO_SECRET_KEY=your_minio_secret_key
MINIO_BUCKET=medportal
```

### 6. Сборка и запуск

```bash
mvn clean package -DskipTests
java -jar target/medportal-2.0.0.jar
```

Приложение запустится на `http://localhost:8080`.

---

## Конфигурация (`application.yml`)

---

## Требования

- **Java 17+**
- **Maven 3.8+**
- **PostgreSQL 14+**
- **Redis 7+**
- **MinIO** (или S3-совместимое хранилище)
- **Аккаунт Mailjet** (для email-уведомлений)

---

## Установка и запуск

### 1. Клонирование репозитория

```bash
git clone https://gitlab.com/ildarsafa5/med-portal.git
cd med-portal
```

### 2. Создание базы данных

```sql
CREATE DATABASE med_portal;
```

### 3. Запуск Redis

```bash
redis-server
```

### 4. Запуск MinIO

```bash
minio server /data --console-address ":9001"
```

### 5. Настройка переменных окружения

Создайте файл `.env` или задайте переменные окружения:

```env
DB_USERNAME=your_db_user
DB_PASSWORD=your_db_password

MAILJET_API_KEY=your_mailjet_api_key
MAILJET_API_SECRET=your_mailjet_api_secret
MAILJET_FROM_EMAIL=noreply@yourdomain.com

MINIO_ACCESS_KEY=your_minio_access_key
MINIO_SECRET_KEY=your_minio_secret_key
MINIO_BUCKET=medportal
```

### 6. Сборка и запуск

```bash
mvn clean package -DskipTests
java -jar target/medportal-2.0.0.jar
```

Приложение запустится на `http://localhost:8080`.

---

## Конфигурация (`application.yml`)

| Параметр | По умолчанию | Описание |
|---|---|---|
| `server.port` | `8080` | Порт сервера |
| `spring.datasource.url` | `jdbc:postgresql://localhost:5432/med_portal` | URL PostgreSQL |
| `spring.data.redis.host` | `localhost` | Хост Redis |
| `spring.data.redis.port` | `6379` | Порт Redis |
| `spring.cache.redis.time-to-live` | `900000` мс (15 мин) | TTL кэша |
| `spring.servlet.multipart.max-file-size` | `6MB` | Максимальный размер загружаемого файла |
| `minio.url` | `http://localhost:9000` | URL MinIO |

---

## API-эндпоинты

Интерактивная документация доступна по адресу: `http://localhost:8080/swagger-ui/index.html`

### Аутентификация

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `POST` | `/auth/login` | Все | Вход (form-login: `email`, `password`) |
| `POST` | `/auth/logout` | Авторизованные | Выход |

### Регистрация

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `POST` | `/patients` | Все | Регистрация пациента |
| `POST` | `/doctors` | Все | Регистрация врача |

### Врачи

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `GET` | `/doctors` | Все | Список всех врачей |
| `GET` | `/doctors/{id}` | Все | Профиль врача |
| `PUT` | `/doctors` | `DOCTOR` | Обновление своего профиля |

### Пациенты

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `GET` | `/patients/{id}` | `PATIENT` | Профиль пациента |
| `PUT` | `/patients` | `PATIENT` | Обновление своего профиля |

### Записи на приём

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `POST` | `/appointments` | `PATIENT` | Создать запись |
| `GET` | `/appointments` | `PATIENT` | История записей пациента |
| `POST` | `/appointments/{id}/confirm` | `DOCTOR` | Подтвердить запись |
| `POST` | `/appointments/{id}/start` | `DOCTOR` | Начать приём |
| `POST` | `/appointments/{id}/complete` | `DOCTOR` | Завершить приём |
| `POST` | `/appointments/{id}/cancel` | `PATIENT`, `DOCTOR` | Отменить запись |

### Рабочие часы

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `POST` | `/working-hours` | `DOCTOR` | Добавить рабочий интервал |
| `DELETE` | `/working-hours/{id}` | `DOCTOR` | Удалить рабочий интервал |
| `GET` | `/working-hours/{doctorId}/slots/{date}` | `PATIENT` | Свободные слоты на дату |

### Специализации

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `GET` | `/specializations` | Все | Список специализаций |
| `POST` | `/specializations` | `ADMIN` | Создать специализацию |
| Параметр | По умолчанию | Описание |
|---|---|---|
| `server.port` | `8080` | Порт сервера |
| `spring.datasource.url` | `jdbc:postgresql://localhost:5432/med_portal` | URL PostgreSQL |
| `spring.data.redis.host` | `localhost` | Хост Redis |
| `spring.data.redis.port` | `6379` | Порт Redis |
| `spring.cache.redis.time-to-live` | `900000` мс (15 мин) | TTL кэша |
| `spring.servlet.multipart.max-file-size` | `6MB` | Максимальный размер загружаемого файла |
| `minio.url` | `http://localhost:9000` | URL MinIO |

---

## API-эндпоинты

Интерактивная документация доступна по адресу: `http://localhost:8080/swagger-ui/index.html`

### Аутентификация

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `POST` | `/auth/login` | Все | Вход (form-login: `email`, `password`) |
| `POST` | `/auth/logout` | Авторизованные | Выход |

### Регистрация

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `POST` | `/patients` | Все | Регистрация пациента |
| `POST` | `/doctors` | Все | Регистрация врача |

### Врачи

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `GET` | `/doctors` | Все | Список всех врачей |
| `GET` | `/doctors/{id}` | Все | Профиль врача |
| `PUT` | `/doctors` | `DOCTOR` | Обновление своего профиля |

### Пациенты

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `GET` | `/patients/{id}` | `PATIENT` | Профиль пациента |
| `PUT` | `/patients` | `PATIENT` | Обновление своего профиля |

### Записи на приём

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `POST` | `/appointments` | `PATIENT` | Создать запись |
| `GET` | `/appointments` | `PATIENT` | История записей пациента |
| `POST` | `/appointments/{id}/confirm` | `DOCTOR` | Подтвердить запись |
| `POST` | `/appointments/{id}/start` | `DOCTOR` | Начать приём |
| `POST` | `/appointments/{id}/complete` | `DOCTOR` | Завершить приём |
| `POST` | `/appointments/{id}/cancel` | `PATIENT`, `DOCTOR` | Отменить запись |

### Рабочие часы

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `POST` | `/working-hours` | `DOCTOR` | Добавить рабочий интервал |
| `DELETE` | `/working-hours/{id}` | `DOCTOR` | Удалить рабочий интервал |
| `GET` | `/working-hours/{doctorId}/slots/{date}` | `PATIENT` | Свободные слоты на дату |

### Специализации

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `GET` | `/specializations` | Все | Список специализаций |
| `POST` | `/specializations` | `ADMIN` | Создать специализацию |
| `PUT` | `/specializations/{id}` | `ADMIN` | Обновить специализацию |
| `DELETE` | `/specializations/{id}` | `ADMIN` | Удалить специализацию |

### Файлы

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `POST` | `/files/upload?folder=...` | `DOCTOR` | Загрузить файл (до 6MB) |
| `POST` | `/files/download` | `PATIENT`, `DOCTOR` | Получить временную ссылку на файл |

---

## Безопасность

- Аутентификация через **Spring Security form-login** (сессии в JSESSIONID cookie)
- Пароли хешируются через **BCrypt** (strength=12)
- Разграничение доступа по ролям (`ROLE_PATIENT`, `ROLE_DOCTOR`, `ROLE_ADMIN`)
- Кастомный `CustomPermissionEvaluator` для проверки владения ресурсом (например, пациент видит только свои записи)

---

## Кэширование

Используется **Redis** с TTL 15 минут. Кэшируются:

- Списки записей на приём по ID пациента: ключ `appointments::patient:{id}`
- Списки записей на приём по ID врача: ключ `appointments::doctor:{id}`

При создании, подтверждении или отмене записи соответствующие ключи инвалидируются через `@CacheEvict`.

---

## Email-уведомления

Отправка писем выполняется **асинхронно** через выделенный пул потоков (`emailExecutor`) посредством Mailjet API v3.1. Уведомления отправляются при изменении статуса записи на приём.

---

## Страницы приложения

| URL | Описание |
|---|---|
| `/` или `/main` | Главная страница |
| `/auth/login` | Страница входа |
| `/auth/register` | Страница регистрации |
| `/doctor/all` | Каталог врачей |
| `/doctor/{id}` | Профиль врача |
| `/patient/profile` | Личный кабинет пациента |
| `/doctor/profile` | Личный кабинет врача |
| `/appointment/reception` | Запись на приём |
| `/appointment/history` | История приёмов |
| `/working-hour` | Управление расписанием (врач) |
| `/admin` | Панель администратора |

---

## Структура базы данных — инициализация через Hibernate DDL

Схема создаётся автоматически при первом запуске (`spring.jpa.hibernate.ddl-auto: update`). Для продакшена рекомендуется заменить на `validate` и применять миграции через Flyway или Liquibase.

---

## Переменные окружения — сводная таблица

| Переменная | Описание |
|---|---|
| `DB_USERNAME` | Логин PostgreSQL |
| `DB_PASSWORD` | Пароль PostgreSQL |
| `MAILJET_API_KEY` | API-ключ Mailjet |
| `MAILJET_API_SECRET` | Секрет Mailjet |
| `PUT` | `/specializations/{id}` | `ADMIN` | Обновить специализацию |
| `DELETE` | `/specializations/{id}` | `ADMIN` | Удалить специализацию |

### Файлы

| Метод | URL | Доступ | Описание |
|---|---|---|---|
| `POST` | `/files/upload?folder=...` | `DOCTOR` | Загрузить файл (до 6MB) |
| `POST` | `/files/download` | `PATIENT`, `DOCTOR` | Получить временную ссылку на файл |

---

## Безопасность

- Аутентификация через **Spring Security form-login** (сессии в JSESSIONID cookie)
- Пароли хешируются через **BCrypt** (strength=12)
- Разграничение доступа по ролям (`ROLE_PATIENT`, `ROLE_DOCTOR`, `ROLE_ADMIN`)
- Кастомный `CustomPermissionEvaluator` для проверки владения ресурсом (например, пациент видит только свои записи)

---

## Кэширование

Используется **Redis** с TTL 15 минут. Кэшируются:

- Списки записей на приём по ID пациента: ключ `appointments::patient:{id}`
- Списки записей на приём по ID врача: ключ `appointments::doctor:{id}`

При создании, подтверждении или отмене записи соответствующие ключи инвалидируются через `@CacheEvict`.

---

## Email-уведомления

Отправка писем выполняется **асинхронно** через выделенный пул потоков (`emailExecutor`) посредством Mailjet API v3.1. Уведомления отправляются при изменении статуса записи на приём.

---

## Страницы приложения

| URL | Описание |
|---|---|
| `/` или `/main` | Главная страница |
| `/auth/login` | Страница входа |
| `/auth/register` | Страница регистрации |
| `/doctor/all` | Каталог врачей |
| `/doctor/{id}` | Профиль врача |
| `/patient/profile` | Личный кабинет пациента |
| `/doctor/profile` | Личный кабинет врача |
| `/appointment/reception` | Запись на приём |
| `/appointment/history` | История приёмов |
| `/working-hour` | Управление расписанием (врач) |
| `/admin` | Панель администратора |

---

## Структура базы данных — инициализация через Hibernate DDL

Схема создаётся автоматически при первом запуске (`spring.jpa.hibernate.ddl-auto: update`). Для продакшена рекомендуется заменить на `validate` и применять миграции через Flyway или Liquibase.

---

## Переменные окружения — сводная таблица

| Переменная | Описание |
|---|---|
| `DB_USERNAME` | Логин PostgreSQL |
| `DB_PASSWORD` | Пароль PostgreSQL |
| `MAILJET_API_KEY` | API-ключ Mailjet |
| `MAILJET_API_SECRET` | Секрет Mailjet |
| `MAILJET_FROM_EMAIL` | Адрес отправителя писем |
| `MINIO_ACCESS_KEY` | Access key MinIO |
| `MINIO_SECRET_KEY` | Secret key MinIO |
| `MINIO_BUCKET` | Название бакета MinIO |
