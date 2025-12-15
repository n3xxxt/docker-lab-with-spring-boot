# Лабораторная работа: Деплой Spring Boot приложения с PostgreSQL через Docker

## Описание

Данный проект представляет собой Spring Boot приложение, подключенное к базе данных PostgreSQL, развернутое с использованием Docker и Docker Compose.

## Требования

- Docker Desktop (или Docker Engine + Docker Compose)
- Git (для клонирования репозитория, если необходимо)

## Структура проекта

- `Dockerfile` - Многоэтапный Dockerfile для сборки и запуска приложения
- `docker-compose.yml` - Конфигурация для запуска Spring Boot приложения и PostgreSQL в контейнерах
- `src/main/resources/db/init.sql` - SQL-скрипт для инициализации базы данных
- `pom.xml` - Конфигурация Maven для сборки проекта
- `src/` - Исходный код Spring Boot приложения

## Конфигурация Docker

### Dockerfile

```dockerfile
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app
COPY lab/pom.xml .
COPY lab/src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Используется многоэтапная сборка:
- Этап `builder`: Использует образ с Maven для компиляции проекта
- Финальный образ: Использует легковесный образ с JRE для запуска скомпилированного JAR-файла

### docker-compose.yml

```yaml
services:
  postgres:
    image: postgres:15
    container_name: postgres-db
    environment:
      POSTGRES_DB: weapon_tracking_lab
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: 123
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data
      - ./src/main/resources/db/init.sql:/docker-entrypoint-initdb.d/init.sql
    networks:
      - app-network

  app:
    build: .
    container_name: spring-boot-app
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/weapon_tracking_lab
    ports:
      - "8080:8080"
    depends_on:
      - postgres
    networks:
      - app-network

volumes:
  postgres_data:

networks:
  app-network:
    driver: bridge
```

## Инструкция по запуску

1. Убедитесь, что Docker Desktop запущен на вашем компьютере

2. Откройте терминал в корневой директории проекта

3. Запустите приложение с помощью Docker Compose:

```bash
docker-compose up --build
```

Альтернативно, можно использовать команду:

```bash
docker compose up --build
```

4. При первом запуске Docker:
   - Скачает необходимые образы (PostgreSQL, Maven, Eclipse Temurin)
   - Выполнит сборку Spring Boot приложения
   - Создаст и запустит контейнеры
   - Инициализирует базу данных с помощью init.sql

5. Дождитесь полной инициализации:
   - База данных PostgreSQL будет доступна на порту 5432
   - Spring Boot приложение будет доступно на порту 8080

6. Проверьте работоспособность:
   - Приложение успешно запущено, когда в логах появится сообщение:
     `[INFO] Started SSpringLabApplication in X seconds` (как показано в подтверждении)
   - База данных инициализирована и готова к работе

7. Доступ к приложению:
   - Откройте в браузере: http://localhost:8080
   - API документация (если настроена): http://localhost:8080/swagger-ui.html

8. Для остановки приложения нажмите `Ctrl+C` в терминале или выполните:

```bash
docker-compose down
```

## Подтверждение работоспособности

Проект успешно протестирован на моем устройстве (Windows) и корректно работает.

**Доказательство успешного запуска:**

1. Docker Compose корректно создал сеть `javalab2_2_app-network`
2. Контейнер с PostgreSQL (`postgres-db`) успешно инициализировал базу данных `weapon_tracking_lab`
3. SQL-скрипт `init.sql` был автоматически выполнен при старте базы данных (созданы таблицы)
4. Spring Boot приложение (`spring-boot-app`) успешно запущено на порту 8080
5. Приложение установило соединение с базой данных через HikariCP
6. Tomcat сервер успешно стартовал
7. Приложение полностью инициализировано и готово к работе

**Ключевые моменты из логов:**
- `database system is ready to accept connections` - PostgreSQL готов к работе
- `HikariPool-1 - Start completed` - Успешное подключение к базе данных
- `Tomcat started on port 8080` - Веб-сервер запущен
- `Started SSpringLabApplication in 17.189 seconds` - Приложение успешно запущено

## Дополнительная информация

- Данные базы данных сохраняются в Docker volume `postgres_data`, что обеспечивает их сохранность между перезапусками
- Использование `depends_on` гарантирует, что приложение запустится только после готовности базы данных
- Переменные окружения настроены для корректной работы приложения с базой данных
- Порт 5432 проброшен на хост, что позволяет подключаться к базе данных извне при необходимости

## Возможные проблемы и решения

1. **Ошибка прав доступа к volume:**
   - Убедитесь, что Docker имеет доступ к рабочей директории
   - В Docker Desktop: Settings → Resources → File Sharing

2. **Проблемы со сборкой Maven:**
   - Проверьте подключение к интернету
   - Убедитесь, что файлы `pom.xml` и `src/` доступны

3. **Порт 8080 или 5432 уже занят:**
   - Остановите другие приложения, использующие эти порты
   - Измените порты в `docker-compose.yml` при необходимости

4. **Проблемы с инициализацией базы данных:**
   - Проверьте корректность SQL-скрипта `init.sql`
   - Убедитесь, что имя базы данных в скрипте совпадает с `POSTGRES_DB`

---

## Подтверждения работы приложения

### Скриншот Docker Desktop
![img.png](img.png)

### Скриншот Swagger UI
![img_1.png](img_1.png)

### Логи при запуске
```
Building and starting Docker containers...
time="2025-11-24T19:16:14+03:00" level=warning msg="C:\\Users\\Andrey\\Documents\\Intelij Projects\\VSULabs\\3 Курс\\Java\\JavaLab2_2\\docker-compose.yml: the attribute `version` is obsolete, it will be ignored, please remove it to avoid potential confusion"
[+] Running 1/1
 ✔ Network javalab2_2_app-network  Rem...                                  0.4s
time="2025-11-24T19:16:15+03:00" level=warning msg="C:\\Users\\Andrey\\Documents\\Intelij Projects\\VSULabs\\3 Курс\\Java\\JavaLab2_2\\docker-compose.yml: the attribute `version` is obsolete, it will be ignored, please remove it to avoid potential confusion"
[+] Building 293.4s (16/16) FINISHED
 => [internal] load local bake definitions                                                                        0.2s
 => => reading from stdin 618B                                                                                    0.2s
 => [internal] load build definition from Dockerfile                                                              0.1s
 => => transferring dockerfile: 412B                                                                              0.1s
 => [internal] load metadata for docker.io/library/maven:3.9-eclipse-temurin-17                                   4.9s
 => [internal] load metadata for docker.io/library/eclipse-temurin:17-jre                                         5.1s
 => [internal] load .dockerignore                                                                                 0.2s
 => => transferring context: 2B                                                                                   0.0s
 => [internal] load build context                                                                                 0.8s
 => => transferring context: 36.16kB                                                                              0.4s
 => [builder 1/5] FROM docker.io/library/maven:3.9-eclipse-temurin-17@sha256:e4a7ace3dc0d645ed97f8d9ad0b0d3f0b  151.2s
 => => resolve docker.io/library/maven:3.9-eclipse-temurin-17@sha256:e4a7ace3dc0d645ed97f8d9ad0b0d3f0b14fa8d1501  0.3s
 => => sha256:8f9d993fddb98e816fed201eed864036a5a3cce8f034dd04c4b1185c2d21fe19 157B / 157B                        1.1s
 => => sha256:a00511e1babb233063c6294048a49d719991f7806496f97253897c1105377f8f 358B / 358B                        0.7s
 => => sha256:00ce8eef72b0087c43f407ab4b87a031f692fb947dcae8ad6774b7ca67ca59c3 850B / 850B                        1.9s
 => => sha256:066840a279bed19a2b7d866b306ab81086efd014dbca8e9a4b00f9577e06e20f 9.24MB / 9.24MB                   25.6s
 => => sha256:a48539624cab4002c7421066e3a4d2e9063cf8a0a261beca2307f41dc3d7c15e 22.54MB / 22.54MB                 35.6s
 => => sha256:67cf99ea3a756f77f1989a181feed90c517d46369d9430b6d37e86797f650a47 159B / 159B                        2.1s
 => => sha256:02d80376fd82870628b01ae6f01bd27552bc9aa3a4cd5be88515f79fe298a87a 2.28kB / 2.28kB                    1.1s
 => => sha256:b88b6ae1b108522b13f2cdc7912b1e5784e2a63268ea6d6d967b4e562b803b6f 144.85MB / 144.85MB               85.2s
 => => sha256:077c4ca28173a06771936e7d2dd6254602c0fa1edee45debed984b4b382915de 22.96MB / 22.96MB                 35.8s
 => => extracting sha256:077c4ca28173a06771936e7d2dd6254602c0fa1edee45debed984b4b382915de                        24.9s
 => => extracting sha256:b88b6ae1b108522b13f2cdc7912b1e5784e2a63268ea6d6d967b4e562b803b6f                        17.2s
 => => extracting sha256:67cf99ea3a756f77f1989a181feed90c517d46369d9430b6d37e86797f650a47                         0.1s
 => => extracting sha256:02d80376fd82870628b01ae6f01bd27552bc9aa3a4cd5be88515f79fe298a87a                         0.1s
 => => extracting sha256:a48539624cab4002c7421066e3a4d2e9063cf8a0a261beca2307f41dc3d7c15e                         3.0s
 => => extracting sha256:066840a279bed19a2b7d866b306ab81086efd014dbca8e9a4b00f9577e06e20f                         0.3s
 => => extracting sha256:00ce8eef72b0087c43f407ab4b87a031f692fb947dcae8ad6774b7ca67ca59c3                         0.1s
 => => extracting sha256:a00511e1babb233063c6294048a49d719991f7806496f97253897c1105377f8f                         0.0s
 => => extracting sha256:8f9d993fddb98e816fed201eed864036a5a3cce8f034dd04c4b1185c2d21fe19                         0.0s
 => [stage-1 1/3] FROM docker.io/library/eclipse-temurin:17-jre@sha256:75ab7d1b4b18483e9245342cbee253b558952c1  130.3s
 => => resolve docker.io/library/eclipse-temurin:17-jre@sha256:75ab7d1b4b18483e9245342cbee253b558952c1def5c1c189  0.4s
 => => sha256:2581bc3ff3b6d9f257d5b3f64a3d86de4713b0ffefbb3189693db6e3785a9e79 2.28kB / 2.28kB                    0.7s
 => => sha256:469f7f46f06bf8f05ffa00c679b9cfed78488d3273e4ad9a245a063d965a2083 158B / 158B                        0.9s
 => => sha256:ec1e0321681ccbedcbfd0d195ec926ba8b1fb3ac6881aedeb6107b5d2dfa3f28 47.06MB / 47.06MB                 74.4s
 => => sha256:20043066d3d5c78b45520c5707319835ac7d1f3d7f0dded0138ea0897d6a3188 29.72MB / 29.72MB                 47.4s
 => => sha256:a12c659f8ac16f8d9fc5114f9b2bbc77d6367df6b5f9070ec314a45711853b3a 16.97MB / 16.97MB                 38.7s
 => => extracting sha256:20043066d3d5c78b45520c5707319835ac7d1f3d7f0dded0138ea0897d6a3188                        33.3s
 => => extracting sha256:a12c659f8ac16f8d9fc5114f9b2bbc77d6367df6b5f9070ec314a45711853b3a                        20.8s
 => => extracting sha256:ec1e0321681ccbedcbfd0d195ec926ba8b1fb3ac6881aedeb6107b5d2dfa3f28                        25.4s
 => => extracting sha256:469f7f46f06bf8f05ffa00c679b9cfed78488d3273e4ad9a245a063d965a2083                         0.4s
 => => extracting sha256:2581bc3ff3b6d9f257d5b3f64a3d86de4713b0ffefbb3189693db6e3785a9e79                         0.3s
 => [stage-1 2/3] WORKDIR /app                                                                                    2.0s
 => [builder 2/5] WORKDIR /app                                                                                    0.4s
 => [builder 3/5] COPY pom.xml .                                                                                  0.1s
 => [builder 4/5] COPY src ./src                                                                                  0.2s
 => [builder 5/5] RUN mvn clean package -DskipTests                                                             124.4s
 => [stage-1 3/3] COPY --from=builder /app/target/*.jar app.jar                                                   0.2s
 => exporting to image                                                                                            6.6s
 => => exporting layers                                                                                           5.2s
 => => exporting manifest sha256:46f409fe45ca8042f83563919b7acbef5bf109c560632167b5290f666e019916                 0.0s
 => => exporting config sha256:32eecd23bf2e9eda095adc0a5f2cdfb4949db44a0263d2e7e784b9c6d0861bdd                   0.0s
 => => exporting attestation manifest sha256:91d939ce89afee87115596c12d42fbf83b7b3dfe8e2e0d52a196b8baae704bc0     0.1s
 => => exporting manifest list sha256:e1cf4fabd19f197cbbd20b0fec7db404368cc01491b4107ca9b2a642cf6a6545            0.0s
 => => naming to docker.io/library/javalab2_2-app:latest                                                          0.0s
 => => unpacking to docker.io/library/javalab2_2-app:latest                                                       1.0s
 => resolving provenance for metadata file                                                                        0.2s
[+] Running 4/4
 ✔ javalab2_2-app                  Built                                                                          0.0s
 ✔ Network javalab2_2_app-network  Created                                                                        0.4s
 ✔ Container postgres-db           Created                                                                        1.2s
 ✔ Container spring-boot-app       Created                                                                        0.6s
Attaching to postgres-db, spring-boot-app
postgres-db  | The files belonging to this database system will be owned by user "postgres".
postgres-db  | This user must also own the server process.
postgres-db  |
postgres-db  | The database cluster will be initialized with locale "en_US.utf8".
postgres-db  | The default database encoding has accordingly been set to "UTF8".
postgres-db  | The default text search configuration will be set to "english".
postgres-db  |
postgres-db  | Data page checksums are disabled.
postgres-db  |
postgres-db  | fixing permissions on existing directory /var/lib/postgresql/data ... ok
postgres-db  | creating subdirectories ... ok
postgres-db  | selecting dynamic shared memory implementation ... posix
postgres-db  | selecting default max_connections ... 100
postgres-db  | selecting default shared_buffers ... 128MB
postgres-db  | selecting default time zone ... Etc/UTC
postgres-db  | creating configuration files ... ok
postgres-db  | running bootstrap script ... ok
postgres-db  | performing post-bootstrap initialization ... ok
spring-boot-app  |
spring-boot-app  |   .   ____          _            __ _ _
spring-boot-app  |  /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \


postgres-db      | initdb: warning: enabling "trust" authentication for local connections
spring-boot-app  | ( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \




postgres-db      | initdb: hint: You can change this by editing pg_hba.conf or using the option -A, or --auth-local and --auth-host, the next time you run initdb.


spring-boot-app  |  \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
postgres-db      | syncing data to disk ... ok



spring-boot-app  |   '  |____| .__|_| |_|_| |_\__, | / / / /
postgres-db      |
postgres-db      |




spring-boot-app  |  =========|_|==============|___/=/_/_/_/
postgres-db      | Success. You can now start the database server using:


postgres-db      |
spring-boot-app  |


spring-boot-app  |  :: Spring Boot ::                (v3.4.5)
postgres-db      |     pg_ctl -D /var/lib/postgresql/data -l logfile start


spring-boot-app  |
postgres-db      |




spring-boot-app  | 2025-11-24T16:21:26.273Z  INFO 1 --- [SSpringLab] [           main] r.v.b.n.s.SSpringLabApplication          : Starting SSpringLabApplication v0.0.1-SNAPSHOT using Java 17.0.17 with PID 1 (/app/app.jar started by root in /app)
postgres-db      | waiting for server to start....2025-11-24 16:21:26.098 UTC [49] LOG:  starting PostgreSQL 15.15 (Debian 15.15-1.pgdg13+1) on x86_64-pc-linux-gnu, compiled by gcc (Debian 14.2.0-19) 14.2.0, 64-bit


v View in Docker Desktop   o View Config   w Enable Watch

spring-boot-app  | 2025-11-24T16:21:26.302Z  INFO 1 --- [SSpringLab] [           main] r.v.b.n.s.SSpringLabApplication          : No active profile set, falling back to 1 default profile: "default"


postgres-db      | 2025-11-24 16:21:26.111 UTC [49] LOG:  listening on Unix socket "/var/run/postgresql/.s.PGSQL.5432"
postgres-db      | 2025-11-24 16:21:26.181 UTC [52] LOG:  database system was shut down at 2025-11-24 16:21:24 UTC
postgres-db      | 2025-11-24 16:21:26.246 UTC [49] LOG:  database system is ready to accept connections
postgres-db      |  done
postgres-db      | server started
postgres-db      | CREATE DATABASE
postgres-db      |
postgres-db      |
postgres-db      | /usr/local/bin/docker-entrypoint.sh: running /docker-entrypoint-initdb.d/init.sql
postgres-db      | CREATE TABLE
postgres-db      | CREATE TABLE
postgres-db      |
postgres-db      |
postgres-db      | 2025-11-24 16:21:28.836 UTC [49] LOG:  received fast shutdown request
postgres-db      | waiting for server to shut down....2025-11-24 16:21:28.873 UTC [49] LOG:  aborting any active transactions
postgres-db      | 2025-11-24 16:21:28.926 UTC [49] LOG:  background worker "logical replication launcher" (PID 55) exited with exit code 1
postgres-db      | 2025-11-24 16:21:28.927 UTC [50] LOG:  shutting down
postgres-db      | 2025-11-24 16:21:28.945 UTC [50] LOG:  checkpoint starting: shutdown immediate
postgres-db      | .2025-11-24 16:21:30.122 UTC [50] LOG:  checkpoint complete: wrote 934 buffers (5.7%); 0 WAL file(s) added, 0 removed, 0 recycled; write=0.421 s, sync=0.671 s, total=1.196 s; sync files=311, longest=0.017 s, average=0.003 s; distance=4289 kB, estimate=4289 kB
postgres-db      | 2025-11-24 16:21:30.232 UTC [49] LOG:  database system is shut down
postgres-db      |  done
postgres-db      | server stopped
postgres-db      |
postgres-db      | PostgreSQL init process complete; ready for start up.
postgres-db      |
postgres-db      | 2025-11-24 16:21:30.589 UTC [1] LOG:  starting PostgreSQL 15.15 (Debian 15.15-1.pgdg13+1) on x86_64-pc-linux-gnu, compiled by gcc (Debian 14.2.0-19) 14.2.0, 64-bit
postgres-db      | 2025-11-24 16:21:30.600 UTC [1] LOG:  listening on IPv4 address "0.0.0.0", port 5432
postgres-db      | 2025-11-24 16:21:30.600 UTC [1] LOG:  listening on IPv6 address "::", port 5432
postgres-db      | 2025-11-24 16:21:30.630 UTC [1] LOG:  listening on Unix socket "/var/run/postgresql/.s.PGSQL.5432"
postgres-db      | 2025-11-24 16:21:30.683 UTC [67] LOG:  database system was shut down at 2025-11-24 16:21:30 UTC
postgres-db      | 2025-11-24 16:21:30.763 UTC [1] LOG:  database system is ready to accept connections
spring-boot-app  | 2025-11-24T16:21:33.990Z  INFO 1 --- [SSpringLab] [           main] .s.d.r.c.RepositoryConfigurationDelegate : Bootstrapping Spring Data JDBC repositories in DEFAULT mode.
spring-boot-app  | 2025-11-24T16:21:34.072Z  INFO 1 --- [SSpringLab] [           main] .s.d.r.c.RepositoryConfigurationDelegate : Finished Spring Data repository scanning in 55 ms. Found 0 JDBC repository interfaces.
spring-boot-app  | 2025-11-24T16:21:35.427Z  INFO 1 --- [SSpringLab] [           main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat initialized with port 8080 (http)
spring-boot-app  | 2025-11-24T16:21:35.473Z  INFO 1 --- [SSpringLab] [           main] o.apache.catalina.core.StandardService   : Starting service [Tomcat]
spring-boot-app  | 2025-11-24T16:21:35.474Z  INFO 1 --- [SSpringLab] [           main] o.apache.catalina.core.StandardEngine    : Starting Servlet engine: [Apache Tomcat/10.1.40]
spring-boot-app  | 2025-11-24T16:21:35.623Z  INFO 1 --- [SSpringLab] [           main] o.a.c.c.C.[Tomcat].[localhost].[/]       : Initializing Spring embedded WebApplicationContext
spring-boot-app  | 2025-11-24T16:21:35.638Z  INFO 1 --- [SSpringLab] [           main] w.s.c.ServletWebServerApplicationContext : Root WebApplicationContext: initialization completed in 8661 ms
spring-boot-app  | 2025-11-24T16:21:38.723Z  INFO 1 --- [SSpringLab] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Starting...
spring-boot-app  | 2025-11-24T16:21:39.594Z  INFO 1 --- [SSpringLab] [           main] com.zaxxer.hikari.pool.HikariPool        : HikariPool-1 - Added connection org.postgresql.jdbc.PgConnection@3e6ec74
spring-boot-app  | 2025-11-24T16:21:39.604Z  INFO 1 --- [SSpringLab] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Start completed.
spring-boot-app  | 2025-11-24T16:21:40.368Z  INFO 1 --- [SSpringLab] [           main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat started on port 8080 (http) with context path '/'
spring-boot-app  | 2025-11-24T16:21:40.424Z  INFO 1 --- [SSpringLab] [           main] r.v.b.n.s.SSpringLabApplication          : Started SSpringLabApplication in 17.189 seconds (process running for 20.364)
spring-boot-app  | 2025-11-24T16:21:54.535Z  INFO 1 --- [SSpringLab] [nio-8080-exec-1] o.a.c.c.C.[Tomcat].[localhost].[/]       : Initializing Spring DispatcherServlet 'dispatcherServlet'
spring-boot-app  | 2025-11-24T16:21:54.545Z  INFO 1 --- [SSpringLab] [nio-8080-exec-1] o.s.web.servlet.DispatcherServlet        : Initializing Servlet 'dispatcherServlet'
spring-boot-app  | 2025-11-24T16:21:54.585Z  INFO 1 --- [SSpringLab] [nio-8080-exec-1] o.s.web.servlet.DispatcherServlet        : Completed initialization in 34 ms
spring-boot-app  | 2025-11-24T16:22:05.192Z  INFO 1 --- [SSpringLab] [nio-8080-exec-4] o.springdoc.api.AbstractOpenApiResource  : Init duration for springdoc-openapi is: 5434 ms

```