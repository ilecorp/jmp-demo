# Локальный запуск в IDE

## Требования

- JDK 21.
- Docker с Docker Compose.
- Node.js 20 и npm.
- IDE с поддержкой Spring Boot и Vue.
- Сервисный токен для чтения закрытых зависимостей из GitHub Packages.

Значения в `.env.example` предназначены только для локального демонстрационного окружения.

### Токен GitHub Packages для Maven и npm

Получите сервисный токен у владельца <https://github.com/ilecorp/jmp-demo> и экспортируйте его перед установкой зависимостей:

```bash
export PKG_GITHUB_COM=YOUR_SERVICE_TOKEN
```

Одна переменная используется и для Maven, и для npm.

## 1. Подготовка настроек

Выполнить из корня репозитория:

```bash
cp .env.example .env
cp vue/.env.example vue/.env.local
```

Файл `.env` из корня репозитория используется одновременно для Docker Compose и Spring Boot. Vue загружает `vue/.env.local` через Vite.

Если локальные контейнеры и volumes уже созданы с другими учётными данными, в новый `.env` нужно перенести прежние значения. Изменение пароля в `.env` не меняет пароль в уже существующем volume PostgreSQL.

## 2. PostgreSQL, Keycloak и MinIO

Из корня репозитория:

```bash
docker compose up -d
```

Compose автоматически находит `compose.yaml` и `.env` в корне репозитория.

## 3. Spring Boot

### Сборка и запуск через Maven

Выполните из корня репозитория:

```bash
export PKG_GITHUB_COM=YOUR_SERVICE_TOKEN

cd jmp-custom
mvn clean install -DskipTests

cd jmp-launcher
mvn --settings ../settings.xml spring-boot:run -Dspring-boot.run.profiles=jlocal,jmigration
```

`clean install` собирает все модули и устанавливает их в локальный Maven-репозиторий. Запуск из `jmp-launcher` обеспечивает правильный относительный путь `../../.env`.

Backend доступен по адресу <http://localhost:4002>

## 4. Vue

Установите зависимости при уже экспортированном `PKG_GITHUB_COM`:

```bash
export PKG_GITHUB_COM=YOUR_SERVICE_TOKEN
npm --prefix vue ci
```

Запустите development-сервер:

```bash
npm --prefix vue run dev
```

Frontend доступен по адресу <http://localhost:4041>

Логин и пароль: jadmin/jadmin

Keycloak попросит сменить пароль при первом входе.

## Справочные адреса

| Сервис | Адрес |
|---|---|
| PostgreSQL | `localhost:4011` |
| Keycloak | <http://localhost:4021> |
| MinIO API | <http://localhost:4031> |