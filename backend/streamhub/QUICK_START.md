# StreamingHub Backend - Quick Start

## 🚀 Run the Application

### Option 1: Using Maven Wrapper (Recommended)
```bash
./mvnw spring-boot:run
```

### Option 2: Using Batch File (Windows)
```bash
run.bat
```

### Option 3: Using Shell Script (Linux/Mac)
```bash
chmod +x run.sh
./run.sh
```

## ✅ Verify It's Working

1. **Backend is running**: http://localhost:8080
2. **Test endpoint**: http://localhost:8080/api/test/hello
3. **H2 Console**: http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:mem:streamhub`
   - Username: `sa`
   - Password: `password`

## 🎯 Test the APIs

### 1. Test Basic Endpoint
```bash
curl http://localhost:8080/api/test/hello
```

### 2. Test Authentication
```bash
# Sign up
curl -X POST http://localhost:8080/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User","email":"test@example.com","password":"password123"}'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"password123"}'
```

### 3. Test Movies API
```bash
curl http://localhost:8080/api/movies
```

### 4. Test Categories API
```bash
curl http://localhost:8080/api/categories
```

## 📊 Sample Data

The application comes with pre-loaded data:
- **20+ movies** with images and descriptions
- **8 categories** (Action, Comedy, Drama, etc.)
- **Test users**:
  - Admin: `admin@streamhub.com` / `password`
  - User: `john@example.com` / `password`

## 🔧 Troubleshooting

### Port Already in Use
If port 8080 is busy, change it in `src/main/resources/application.properties`:
```properties
server.port=8081
```

### Maven Issues
Make sure you have Java 17+ installed:
```bash
java -version
```

### Database Issues
The app uses H2 in-memory database by default. No setup required!

## 🎬 Frontend Integration

Your frontend in the `VideoStreaming/` folder can now connect to:
- Base URL: `http://localhost:8080/api`
- Authentication: JWT tokens
- CORS: Enabled for all origins

---

**That's it! Your Spring Boot backend is ready to use! 🎉**


















