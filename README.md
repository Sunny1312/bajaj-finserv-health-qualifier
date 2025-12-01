# Bajaj Finserv Health - Java Qualifier 🏥

> An automated Spring Boot solution that generates webhooks, solves SQL challenges, and submits answers—all on startup. No manual intervention required.

## 💡 What This Does

Hit run, and watch it work:
1. **Generates webhook** by calling Bajaj API with your credentials
2. **Receives SQL challenge** based on your registration number
3. **Solves the query** using CTEs and window functions
4. **Submits solution** with JWT authentication

**That's it.** The entire flow is automated.

## 🎯 The SQL Challenge

**Problem**: Find the highest-paid employee in each department, excluding payments made on the 1st of each month.

**My Solution**: Multi-table JOIN with filtered aggregations, using `ROW_NUMBER()` to rank employees by total salary within departments.

```sql
-- Simplified version (actual query is more complex)
SELECT dept_name, employee_name, total_salary, age
FROM filtered_payments
WHERE rank = 1
```

## 🏗️ Architecture

```
WebhookIntegrationService (orchestrator)
    ↓
    ├─→ Calls API with credentials
    ├─→ Extracts webhook URL & JWT token  
    ├─→ Gets SQL solution from SqlQueryService
    └─→ Submits solution with Authorization header
```

**Key Files**:
- `WebhookIntegrationService.java` - Manages the entire workflow
- `SqlQueryService.java` - Generates SQL based on registration number
- `application.properties` - API endpoints and configuration

## 🛠️ Tech Stack

- **Java 17** + **Spring Boot 3.2.0**
- **RestTemplate** for HTTP calls
- **Maven** for build management

## 🚀 Quick Start

**1. Clone & Navigate**
```bash
git clone https://github.com/Sunny1312/bajaj-finserv-health-qualifier.git
cd bajaj-finserv-health-qualifier
```

**2. Build**
```bash
mvn clean package
```

**3. Run**
```bash
java -jar target/bajaj-finserv-health-qualifier.jar
```

**Expected Output**:
```
✅ Webhook generated successfully
✅ SQL query constructed for Question 1
✅ Solution submitted with JWT token
✅ Response: {"status":"success"}
```

## 📊 What Makes This Work

**Smart Automation**: Uses Spring Boot's `ApplicationReadyEvent` to trigger the entire workflow on startup—no controllers, no manual API calls.

**Dynamic SQL Generation**: Parses registration number to determine which question to solve (odd = Q1, even = Q2), then constructs the appropriate query.

**Secure Submission**: Extracts JWT token from the webhook response and includes it in the `Authorization: Bearer` header when submitting the solution.

## ✅ Assignment Requirements

- [x] POST request to generate webhook on startup
- [x] Parse webhook URL and JWT token from response
- [x] Solve SQL problem based on registration number
- [x] Submit solution with proper authorization headers
- [x] No controllers created (pure backend automation)
- [x] Executable JAR file included
- [x] Public GitHub repository

## 🎓 Key Learnings

- Event-driven architecture in Spring Boot
- RESTful API integration with JWT authentication
- Complex SQL with CTEs and window functions
- Building production-ready executable JARs

## 👨‍💻 Author

**Surya Sunanda Meesala** - [@Sunny1312](https://github.com/Sunny1312)

---

⭐ **Built for Bajaj Finserv Health Qualifier Round**
