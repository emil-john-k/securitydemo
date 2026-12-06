# Spring Security Demo (`securitydemo`)

A simple Spring Boot REST API demonstrating role-based authentication and authorization with **Spring Security**, **HTTP Basic Auth**, and in-memory user management.

## Tech Stack
- **Java:** 17
- **Framework:** Spring Boot 4.2.0 / Spring Security
- **Build Tool:** Maven
- **Server Port:** `8000`

## Project Structure
```text
src/main/
├── java/com/example/securitydemo/
│   ├── SecurityDemoApplication.java   # Application entry point
│   ├── config/
│   │   └── SecurityConfig.java        # SecurityFilterChain, BCrypt, InMemoryUserDetailsManager
│   └── controller/
│       └── DemoController.java        # Public, User, and Admin REST endpoints
└── resources/
    └── application.yml                # Server port & app configuration


## Default In-Memory Users
| Username | Password | Role | Permitted Paths |
| :--- | :--- | :--- | :--- |
| `user` | `user123` | `USER` | `/public/**`, `/user/**` |
| `admin` | `admin123` | `ADMIN` | `/public/**`, `/user/**`, `/admin/**` |

## Endpoints
| Method | Path | Access | Description |
| :--- | :--- | :--- | :--- |
| `GET` | `/public` | Anyone (`permitAll`) | Public test endpoint |
| `POST` | `/public/echo` | Anyone (`permitAll`) | Echoes incoming JSON payload |
| `GET` | `/user` | `USER`, `ADMIN` | Returns authenticated username and authorities |
| `GET` | `/user/{id}` | `USER`, `ADMIN` | Returns path `id` and caller username |
| `POST` | `/user` | `USER`, `ADMIN` | Creates a sample resource (`201 Created`) |
| `GET` | `/admin` | `ADMIN` only | Returns admin endpoint details |
| `POST` | `/admin` | `ADMIN` only | Executes an admin action (`201 Created`) |

## Run Locally
```bash
git clone https://github.com/emil-john-k/securitydemo.git
cd securitydemo
mvn spring-boot:run
```
Base URL: `http://localhost:8000`

## Testing with `curl`
```bash
# 1. Public GET (200 OK)
curl -i http://localhost:8000/public

# 2. Public POST (200 OK)
curl -i -X POST http://localhost:8000/public/echo \
  -H "Content-Type: application/json" \
  -d '{"message":"hello"}'

# 3. User GET by ID (200 OK)
curl -i -u user:user123 http://localhost:8000/user/user123

# 4. User POST (201 Created)
curl -i -X POST -u user:user123 http://localhost:8000/user \
  -H "Content-Type: application/json" \
  -d '{"name":"laptop","quantity":1}'

# 5. Admin POST as ADMIN (201 Created)
curl -i -X POST -u admin:admin123 http://localhost:8000/admin \
  -H "Content-Type: application/json" \
  -d '{"action":"reindex","target":"users"}'

# 6. Admin GET as USER (403 Forbidden)
curl -i -u user:user123 http://localhost:8000/admin

# 7. Protected route with no credentials (401 Unauthorized)
curl -i http://localhost:8000/user/user123
```

## Testing in Postman
1. Set HTTP method (`GET` or `POST`) and enter `http://localhost:8000/<path>`.
2. Under **Authorization**, choose **Basic Auth** and enter `user`/`user123` or `admin`/`admin123` (leave as **No Auth** for `/public` and `/public/echo`).
3. For `POST` requests, open **Body** -> **raw** -> select **JSON** from the format dropdown and provide a JSON body.
4. Click **Send** and verify `200`, `201`, `401`, or `403`.


