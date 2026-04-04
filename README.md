# PawVerse Backend

REST API backend cho hệ thống thương mại điện tử thú cưng **PawVerse**, xây dựng bằng Spring Boot.

## Công nghệ sử dụng

| Công nghệ | Phiên bản |
|---|---|
| Java | 21 |
| Spring Boot | 3.2.5 |
| Spring Security | 6.x |
| Spring Data JPA | 3.x |
| MySQL | 8.0 |
| H2 Database | (development) |
| JWT (jjwt) | 0.12.3 |
| Lombok | latest |
| Maven | 3.9.x |

## Cấu trúc dự án

```
CCPawVerse/
├── src/
│   └── main/
│       ├── java/com/doan/CCPawVerse/
│       │   ├── CcPawVerseApplication.java
│       │   ├── config/          # Cấu hình Spring (Security, CORS...)
│       │   ├── controller/      # REST API Controllers
│       │   ├── dto/             # Data Transfer Objects
│       │   ├── entity/          # JPA Entities
│       │   ├── exception/       # Global Exception Handler
│       │   ├── repository/      # Spring Data JPA Repositories
│       │   ├── security/        # JWT Filter, UserDetails...
│       │   └── service/         # Business Logic
│       └── resources/
│           └── application.properties
├── Dockerfile
├── docker-compose.yml
└── pom.xml
```

## Chạy local (Development)

### Yêu cầu
- Java 21+
- Maven 3.9+

### Cấu hình
Mặc định dùng **H2 in-memory database** — không cần cài MySQL khi dev.

```properties
# src/main/resources/application.properties
spring.datasource.url=jdbc:h2:mem:pawversedb
spring.h2.console.enabled=true
server.port=8080
```

### Khởi động
```bash
./mvnw spring-boot:run
```

API sẽ chạy tại: `http://localhost:8080`

H2 Console: `http://localhost:8080/h2-console`

## Chạy với Docker

### Build và chạy toàn bộ hệ thống (MySQL + Backend + Frontend)

```bash
docker-compose up -d
```

### Chỉ chạy backend
```bash
docker build -t pawverse-backend .
docker run -p 8080:8080 pawverse-backend
```

### Biến môi trường (Docker)

| Biến | Giá trị mặc định | Mô tả |
|---|---|---|
| `SPRING_DATASOURCE_URL` | `jdbc:mysql://mysql:3306/pawversedb` | JDBC URL |
| `SPRING_DATASOURCE_USERNAME` | `pawverse` | DB username |
| `SPRING_DATASOURCE_PASSWORD` | `pawverse123` | DB password |
| `APP_JWT_SECRET` | *(set trong compose)* | JWT secret key |
| `APP_JWT_EXPIRATION` | `86400000` | Token TTL (ms) |

## API Endpoints

| Method | Endpoint | Mô tả |
|---|---|---|
| `POST` | `/api/auth/register` | Đăng ký tài khoản |
| `POST` | `/api/auth/login` | Đăng nhập, trả JWT |
| `GET` | `/api/products` | Danh sách sản phẩm |
| `GET` | `/api/products/{id}` | Chi tiết sản phẩm |
| `GET` | `/api/categories` | Danh mục sản phẩm |
| `POST` | `/api/orders` | Tạo đơn hàng *(requires auth)* |
| `GET` | `/api/orders` | Lịch sử đơn hàng *(requires auth)* |

## CI/CD

Pipeline tự động qua **GitHub Actions** (`.github/workflows/ci-backend.yml`):

1. Push lên nhánh `main`
2. Maven build + package JAR
3. Docker build image
4. Push lên Docker Hub: `farolnguyen824/pawverse-backend:latest`
5. Deploy tự động lên VPS qua SSH

## Docker Hub

Image: [`farolnguyen824/pawverse-backend`](https://hub.docker.com/r/farolnguyen824/pawverse-backend)

```bash
docker pull farolnguyen824/pawverse-backend:latest
```

## Repository liên quan

- **Frontend**: https://github.com/farolnguyen/-CC-FrontendPawVerse
- **Backend**: https://github.com/farolnguyen/-CC-PawVerse
