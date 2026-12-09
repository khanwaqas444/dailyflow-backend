# DailyFlow — Phase 1 (corrected starter)

DailyFlow is a task-management application starter using Java 21, Spring Boot microservices,
Spring Cloud Gateway, Eureka, MySQL, Redis, and an Angular starter folder.

## Prerequisites
- JDK 21
- Apache Maven 3.9+
- Docker Desktop
- Node.js 22.12+ and npm (for the frontend)

## Important: open the correct folder
Extract this ZIP, then open the extracted `dailyflow-phase1-fixed` folder in IntelliJ.
The root folder must contain `pom.xml` and `docker-compose.yml`.

## 1. Verify Maven from the project root
Open IntelliJ Terminal and run:
```powershell
cd D:\dailyflow-phase1-fixed
mvn -version
```
If your extracted folder is elsewhere, use that actual path.

## 2. Start MySQL and Redis
```powershell
docker compose up -d
docker compose ps
```
MySQL is exposed on port 3306 and Redis on port 6379.
Development-only MySQL credentials: user `dailyflow`, password `dailyflow_dev`.

## 3. Build all backend modules
Run from the folder containing the root `pom.xml`:
```powershell
mvn clean package
```

## 4. Start services (one terminal per command)
Start Eureka first:
```powershell
mvn -pl discovery-server spring-boot:run
```
Then in separate terminals:
```powershell
mvn -pl auth-service spring-boot:run
mvn -pl user-service spring-boot:run
mvn -pl task-service spring-boot:run
mvn -pl notification-service spring-boot:run
mvn -pl api-gateway spring-boot:run
```

## 5. URLs
- Eureka dashboard: http://localhost:8761
- API Gateway: http://localhost:8080
- Auth health: http://localhost:8081/api/v1/auth/health
- User health: http://localhost:8082/api/v1/user/health
- Task health: http://localhost:8083/api/v1/task/health
- Notification health: http://localhost:8084/api/v1/notification/health

## Current scope
Included: Maven multi-module structure, Eureka, Gateway routes, four service health endpoints,
MySQL databases, Redis container, and configuration.
Not included yet: registration/login/JWT, task CRUD, database entities/repositories, Redis caching,
reminders, production Dockerfiles, Jenkins pipeline, and AWS deployment.

## Notes
- Docker Compose starts only MySQL and Redis; Java services run locally through Maven.
- Do not run Maven from its installation `bin` directory. Run it from this project root.
- This is a development starter; change credentials before any real deployment.
