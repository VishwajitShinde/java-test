# Java Candidate Checklist

Use this checklist to track your progress through the **Java developer** test.

## Phase 1: Setup (30 minutes)

- [ ] Forked/cloned the repository or set up `java-test/`
- [ ] Installed Java 11+
- [ ] Installed Maven 3.6+
- [ ] Installed Node.js 16+
- [ ] Installed dependencies (`npm install` in `node-backend` and `react-frontend`)
- [ ] Started Java backend on port 8080
- [ ] Started Node.js backend on port 3000
- [ ] Started React frontend on port 5173
- [ ] Verified application works end-to-end
- [ ] Tested existing endpoints manually

## Phase 2: Core Requirements (2–3 hours)

### User Creation Endpoint (`POST /api/users`)
- [ ] Added endpoint in Java backend
- [ ] Validates `name`, `email`, `role` fields
- [ ] Validates email format
- [ ] Generates unique ID
- [ ] Returns 201 with created user
- [ ] Returns 400 for invalid input
- [ ] New users appear in `GET /api/users`

### Task Creation Endpoint (`POST /api/tasks`)
- [ ] Added endpoint in Java backend
- [ ] Validates `title`, `status`, `userId` fields
- [ ] Validates status enum (`pending` / `in-progress` / `completed`)
- [ ] Validates `userId` exists
- [ ] Generates unique ID
- [ ] Returns 201 with created task
- [ ] Returns 400 for invalid input
- [ ] New tasks appear in `GET /api/tasks`

### Task Update Endpoint (`PUT /api/tasks/{id}`)
- [ ] Added endpoint in Java backend
- [ ] Supports partial updates
- [ ] Validates `status` if provided
- [ ] Validates `userId` if provided
- [ ] Returns 200 with updated task
- [ ] Returns 404 if task not found
- [ ] Returns 400 for invalid input

### Request Logging
- [ ] Added logging for all Java backend requests
- [ ] Logs HTTP method
- [ ] Logs request path
- [ ] Logs response status code
- [ ] Logs response time/duration
- [ ] Logs errors with context
- [ ] Logs are readable and consistent

## Phase 3: Advanced Requirements (Optional)

- [ ] Data persistence (e.g., database or JSON file)
- [ ] Caching layer with expiration
- [ ] Request validation middleware/filter
- [ ] Enhanced health check
- [ ] Other advanced features

## Phase 4: Code Quality

### Testing
- [ ] Unit tests for service/data store
- [ ] Integration tests for HTTP endpoints
- [ ] Test error cases
- [ ] Test edge cases

### Code Organization
- [ ] Follows Java and Spring naming conventions
- [ ] Methods are focused and single-purpose
- [ ] Meaningful comments for complex logic
- [ ] No unused code

### Error Handling
- [ ] Appropriate HTTP status codes
- [ ] Meaningful error messages
- [ ] Errors logged with context
- [ ] Internal errors not exposed to clients

### Documentation
- [ ] Javadoc on key classes/methods
- [ ] API endpoint documentation
- [ ] Updated README
- [ ] Design decisions documented

## Phase 5: Bonus Tasks (Optional)

- [ ] Authentication/API keys
- [ ] Rate limiting
- [ ] Metrics/observability
- [ ] Database integration

## Submission

- [ ] All required features implemented
- [ ] Code compiles without errors
- [ ] All services run successfully
- [ ] Tests written and passing (if added)
- [ ] Documentation updated
- [ ] Code review notes (optional)

## Notes

### Implementation Summary & Improvements

#### ✅ Core Requirements Completed
- All Phase 2 requirements implemented and tested
- Request logging via `RequestLoggingFilter` (logs method, path, status, duration)
- POST /api/users, POST /api/tasks, PUT /api/tasks/{id} all working

#### 🏗️ Architecture Improvements (Production-Grade)

**1. Request DTOs with Bean Validation**
- `CreateUserRequest` - Declarative validation (@NotBlank, @Email, @Size, etc.)
- `CreateTaskRequest` - Type-safe request handling with validation
- `UpdateTaskRequest` - Supports partial updates with optional fields
- **Why**: Replaced unsafe `Map<String, Object>` with type-safe DTOs
- **Benefit**: Compile-time type checking, automatic validation, IDE autocomplete

**2. Centralized Exception Handling**
- `GlobalExceptionHandler` (@RestControllerAdvice) handles all exceptions
- Consistent error responses via `ErrorResponse` DTO
- Proper HTTP status codes (400, 404, 500)
- Field-level validation error details
- **Why**: Eliminated duplicate try-catch blocks in every controller
- **Benefit**: DRY principle, consistent API error format, maintainability

**3. Custom Exceptions**
- `ResourceNotFoundException` - For 404 errors
- `ValidationException` - For business validation (400 errors)
- **Benefit**: Clear separation between different error types

**4. Type-Safe Enums**
- `TaskStatus` (PENDING, IN_PROGRESS, COMPLETED)
- `UserRole` (DEVELOPER, DESIGNER, MANAGER)
- Case-insensitive parsing with Jackson annotations
- **Benefit**: Compile-time validation, no magic strings

#### 🔒 Validation & Edge Case Handling

**5. Comprehensive Input Validation**
- ✅ Max length constraints (@Size) on all string fields
  - Title: 500 chars, Name: 100 chars, Email: 255 chars
- ✅ Positive integer validation (@Positive) for userId
  - Prevents negative/zero IDs
- ✅ Duplicate email detection
  - Case-insensitive check before user creation
- ✅ Whitespace-only value rejection
  - Update requests with "   " are rejected with 400 error
- ✅ Email format validation (@Email)
- ✅ Required field validation (@NotBlank, @NotNull)

**6. Edge Cases Handled**
- Negative/zero user IDs → 400 Bad Request
- Title/status with only whitespace → 400 Bad Request
- Duplicate emails → 400 "Email already in use"
- Invalid status/role values → 400 with clear error message
- Non-existent task ID in update → 404 Not Found
- Non-existent user ID in task creation → 400 "User not found"
- Very long input strings → 400 "Must not exceed X characters"

#### 📝 Code Quality Improvements

**7. Clean Controllers**
- No business logic - delegates to services
- No exception handling - handled by GlobalExceptionHandler
- Simple, readable methods (5-10 lines each)
- Uses `@Valid` annotation for automatic validation

**8. Service Layer**
- Accepts DTOs instead of primitive parameters
- Throws custom exceptions for error scenarios
- Focused methods with single responsibility
- Proper trimming of all string inputs

**9. Documentation**
- JavaDoc on all public methods
- Comments explaining validation behavior
- Notes on case-insensitive enum handling

#### 🎯 Design Decisions

**Why separate CreateTaskRequest and UpdateTaskRequest?**
- Create: All fields REQUIRED → enforced via @NotBlank/@NotNull
- Update: All fields OPTIONAL → partial updates supported
- Using same DTO would lose create validation
- Industry standard pattern (Spring Data REST, many enterprise apps)

**Why GlobalExceptionHandler instead of try-catch in controllers?**
- DRY: Single source of truth for error handling
- Consistency: Same error format across all endpoints
- Maintainability: Easy to add new exception types
- Separation of concerns: Controllers focus on happy path

**Why Bean Validation over manual validation?**
- Declarative: Validation rules visible at DTO level
- Framework-handled: Spring validates before method execution
- Testable: Can unit test validation rules
- Standard: Industry best practice

#### 🧪 Testing Notes

All endpoints tested with curl:
- ✅ Valid requests return proper data with 201/200
- ✅ Missing fields return 400 with validation errors
- ✅ Invalid email format returns 400
- ✅ Duplicate email returns 400
- ✅ Negative userId returns 400
- ✅ Non-existent task returns 404
- ✅ Whitespace-only values return 400
- ✅ Too-long strings return 400

---

**Tech Stack:**
- Spring Boot 2.7.18
- Bean Validation (javax.validation)
- Jackson (JSON serialization with custom enum handling)
- SLF4J/Logback (structured logging)
- ConcurrentHashMap for thread-safe in-memory storage
