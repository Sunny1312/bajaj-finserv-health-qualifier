# Bajaj Finserv Health - Java Qualifier Assignment 🏥

A Spring Boot application designed to automatically solve and submit SQL challenges through webhook integration. Built as part of the Bajaj Finserv Health technical qualifier round.

## 📋 What Does This Do?

This application demonstrates an automated workflow that:
- Generates a webhook endpoint on startup by calling the Bajaj Finserv Health API
- Receives authentication credentials and submission URL
- Solves a specific SQL problem based on your registration number
- Submits the solution securely using JWT token authentication

The entire process happens automatically when you start the application - no manual intervention required!

## 🎯 The Challenge

The assignment tests your ability to:
- Build RESTful API integrations with Spring Boot
- Handle webhook responses dynamically
- Implement JWT-based authentication
- Solve complex SQL queries involving multiple tables and aggregations
- Package and deploy Spring Boot applications

## 🧩 SQL Problem Solved (Question 1)

**Scenario**: Employee salary tracking system with three interconnected tables

**Task**: Find the highest-paid employee in each department, excluding any payments made on the 1st day of each month

**Tables Used**:
- `DEPARTMENT` - Department information and IDs
- `EMPLOYEE` - Employee personal details and department assignments  
- `PAYMENTS` - Salary payment records with timestamps

**Output Requirements**:
- Department name
- Total salary (excluding 1st-day payments)
- Full employee name (concatenated first and last name)
- Employee's current age

The solution uses Common Table Expressions (CTEs) and window functions to efficiently aggregate filtered payments and rank employees by salary within their departments.

## 🏗️ Project Architecture

```
bajaj-finserv-health-qualifier/
│
├── src/
│   ├── main/
│   │   ├── java/com/bajajfinserv/health/
│   │   │   ├── BajajFinservHealthApplication.java       # Main entry point
│   │   │   │
│   │   │   ├── config/
│   │   │   │   └── RestTemplateConfiguration.java       # HTTP client setup
│   │   │   │
│   │   │   ├── dto/
│   │   │   │   ├── WebhookGenerationRequest.java        # Request payload model
│   │   │   │   ├── WebhookGenerationResponse.java       # Response model
│   │   │   │   └── SolutionSubmissionRequest.java       # Solution payload model
│   │   │   │
│   │   │   └── service/
│   │   │       ├── WebhookIntegrationService.java       # Orchestrates the workflow
│   │   │       └── SqlQueryService.java                 # Generates SQL solutions
│   │   │
│   │   └── resources/
│   │       └── application.properties                    # Application configuration
│   │
│   └── test/                                             # Test directory (expandable)
│
├── target/
│   └── bajaj-finserv-health-qualifier.jar              # Compiled executable
│
├── pom.xml                                               # Maven dependencies
└── README.md                                             # You are here!
```

## 🔑 Key Components Explained

### WebhookIntegrationService
The orchestrator that manages the entire flow. Listens for the application startup event and sequentially:
1. Calls the webhook generation API with your credentials
2. Extracts the webhook URL and access token from the response
3. Retrieves the SQL solution from SqlQueryService
4. Submits the solution to the provided webhook with proper authorization headers

### SqlQueryService  
The brain of the operation. It:
- Parses your registration number to extract the last two digits
- Determines whether to solve Question 1 (odd) or Question 2 (even)
- Constructs the appropriate SQL query using StringBuilder for readability
- Returns the complete solution as a string

### RestTemplateConfiguration
Configures the HTTP client with sensible defaults:
- 15-second connection timeout
- 15-second read timeout
- Ensures the application doesn't hang on slow network responses

## 🚀 Getting Started

### Prerequisites

Make sure you have these installed:
- **Java Development Kit (JDK) 17 or higher**
- **Apache Maven 3.6+**
- **Git** (for version control)
- A stable internet connection (for API calls)

### Quick Setup

**Step 1**: Clone this repository
```bash
git clone https://github.com/YOUR_USERNAME/bajaj-finserv-health-qualifier.git
cd bajaj-finserv-health-qualifier
```

**Step 2**: Update your personal details

Open `src/main/java/com/bajajfinserv/health/service/WebhookIntegrationService.java` and modify:
```java
requestPayload.setName("Your Full Name");
requestPayload.setRegNo("Your Registration Number");
requestPayload.setEmail("your.email@example.com");
```

Also update in `src/main/java/com/bajajfinserv/health/service/SqlQueryService.java`:
```java
private static final String REGISTRATION_NUMBER = "Your Registration Number";
```

**Step 3**: Build the project
```bash
mvn clean package
```

This compiles the code, runs tests, and packages everything into an executable JAR file.

**Step 4**: Run the application
```bash
java -jar target/bajaj-finserv-health-qualifier.jar
```

Watch the console output to see the workflow in action!

## 📊 Expected Console Output

When everything works correctly, you'll see:
```
Application started successfully. Initiating webhook generation process...
Registration number: 20515
Last two digits: 15
Odd registration number - solving Question 1
Webhook generated successfully
Webhook URL: https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA
Generated SQL Query: WITH FilteredPayments AS (SELECT EMP_ID, SUM(AMOUNT)...
Solution submitted successfully to the webhook endpoint
Submission response: {"status":"success","message":"Solution received"}
```

## 🛠️ Technologies Used

- **Spring Boot 3.2.0** - Modern Java application framework
- **Spring Web** - RESTful web services and HTTP clients
- **Jackson** - JSON serialization and deserialization
- **RestTemplate** - Synchronous HTTP client for API calls
- **Maven** - Dependency management and build automation

## 📝 Assignment Requirements Checklist

- ✅ Uses RestTemplate for HTTP communication
- ✅ Sends POST request to generate webhook on startup
- ✅ Parses webhook URL and access token from response
- ✅ Solves SQL problem based on registration number (odd/even)
- ✅ Submits solution with JWT token in Authorization header
- ✅ No controllers or endpoints created (pure backend automation)
- ✅ Executable JAR file generated and tested
- ✅ Public GitHub repository with complete source code

## 🔐 Security Note

The JWT token is dynamically received from the API and used only for the submission request. No hardcoded credentials or tokens are stored in the codebase.

## 🧪 Testing the Application

You can verify the application works by:
1. Running the JAR file and checking console output for success messages
2. Ensuring no error stack traces appear
3. Confirming the "Solution submitted successfully" message appears
4. Checking that the process completes without hanging

## 📦 Building for Submission

To create a fresh build for submission:
```bash
mvn clean package spring-boot:repackage
```

The JAR file will be located at:
```
target/bajaj-finserv-health-qualifier.jar
```

## 🎓 Learning Outcomes

Working on this project helped me understand:
- Event-driven programming in Spring Boot using ApplicationReadyEvent
- RESTful API integration patterns and best practices
- JWT authentication mechanisms in HTTP requests
- Complex SQL query construction with CTEs and window functions
- Maven project structure and dependency management
- Creating self-contained executable JAR files

## 🤝 Acknowledgments

- **Bajaj Finserv Health** for designing this engaging technical challenge
- **Spring Framework Team** for the excellent documentation
- **Stack Overflow Community** for troubleshooting guidance

## 📧 Contact

For any questions or clarifications about this implementation:
- **Email**: your.email@example.com
- **GitHub**: [@Sunny1312](https://github.com/Sunny1312)

## 📄 License

This project was created as part of a technical assessment and is shared for educational purposes.

---

**Built with ☕Java and Spring Boot** 
