# API Testing Commands - Java Backend

Complete set of curl commands to manually test all endpoints and validations.

## Prerequisites

1. Start the Java backend server:
```bash
cd java-backend
mvn spring-boot:run
```

2. Wait for server to start (look for "Started Application" message)

3. Server runs on: `http://localhost:8080`

---

## 1. Health Check

```bash
# Test server is running
curl http://localhost:8080/health
```

**Expected:** `{"status":"ok","message":"Java backend is running"}`

---

## 2. GET Endpoints (Read Operations)

### Get All Users
```bash
curl http://localhost:8080/api/users
```

**Expected:** 200 OK with list of users

### Get User by ID (Valid)
```bash
curl http://localhost:8080/api/users/1
```

**Expected:** 200 OK with user data

### Get User by ID (Not Found)
```bash
curl http://localhost:8080/api/users/999
```

**Expected:** 404 Not Found with error message

### Get All Tasks
```bash
curl http://localhost:8080/api/tasks
```

**Expected:** 200 OK with list of tasks

### Get Tasks (Filter by Status)
```bash
curl "http://localhost:8080/api/tasks?status=pending"
```

**Expected:** 200 OK with filtered tasks

### Get Tasks (Filter by User ID)
```bash
curl "http://localhost:8080/api/tasks?userId=1"
```

**Expected:** 200 OK with user's tasks

### Get Statistics
```bash
curl http://localhost:8080/api/stats
```

**Expected:** 200 OK with statistics

---

## 3. POST /api/users (User Creation)

### ✅ VALID - Create User Successfully
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Johnson",
    "email": "alice@example.com",
    "role": "developer"
  }'
```

**Expected:** 201 Created with user object (id: 4)

### ✅ VALID - Different Role
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Bob Smith",
    "email": "bob@example.com",
    "role": "designer"
  }'
```

**Expected:** 201 Created

### ✅ VALID - Manager Role
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Carol Manager",
    "email": "carol@example.com",
    "role": "manager"
  }'
```

**Expected:** 201 Created

### ❌ INVALID - Missing Name
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "",
    "email": "test@example.com",
    "role": "developer"
  }'
```

**Expected:** 400 Bad Request - "Name is required"

### ❌ INVALID - Missing Email
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "",
    "role": "developer"
  }'
```

**Expected:** 400 Bad Request - "Email is required"

### ❌ INVALID - Invalid Email Format
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "not-an-email",
    "role": "developer"
  }'
```

**Expected:** 400 Bad Request - "Invalid email format"

### ❌ INVALID - Missing Role
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "role": ""
  }'
```

**Expected:** 400 Bad Request - "Role is required"

### ❌ INVALID - Invalid Role
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "role": "invalid-role"
  }'
```

**Expected:** 400 Bad Request - "Invalid role: 'invalid-role'. Must be one of: developer, designer, manager"

### ❌ INVALID - Duplicate Email
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Another John",
    "email": "john@example.com",
    "role": "developer"
  }'
```

**Expected:** 400 Bad Request - "Email 'john@example.com' is already in use"

### ❌ INVALID - Name Too Long (101 characters)
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "AAAAAAAAAABBBBBBBBBBCCCCCCCCCCDDDDDDDDDDEEEEEEEEEEAAAAAAAAAABBBBBBBBBBCCCCCCCCCCDDDDDDDDDDEEEEEEEEEE1",
    "email": "test@example.com",
    "role": "developer"
  }'
```

**Expected:** 400 Bad Request - "Name must not exceed 100 characters"

### ❌ INVALID - Email Too Long (256 characters)
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@example.com",
    "role": "developer"
  }'
```

**Expected:** 400 Bad Request - "Email must not exceed 255 characters"

### ✅ VALID - Multiple Validation Errors
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "",
    "email": "invalid-email",
    "role": ""
  }'
```

**Expected:** 400 with multiple validation errors in array

---

## 4. POST /api/tasks (Task Creation)

### ✅ VALID - Create Task Successfully
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Implement authentication feature",
    "status": "pending",
    "userId": 1
  }'
```

**Expected:** 201 Created with task object

### ✅ VALID - Status: in-progress
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Design user interface",
    "status": "in-progress",
    "userId": 2
  }'
```

**Expected:** 201 Created

### ✅ VALID - Status: completed
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Review code changes",
    "status": "completed",
    "userId": 3
  }'
```

**Expected:** 201 Created

### ✅ VALID - Case Insensitive Status (UPPERCASE)
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test uppercase status",
    "status": "PENDING",
    "userId": 1
  }'
```

**Expected:** 201 Created (status normalized to "pending")

### ✅ VALID - Case Insensitive Status (MixedCase)
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test mixed case status",
    "status": "In-Progress",
    "userId": 1
  }'
```

**Expected:** 201 Created (status normalized to "in-progress")

### ❌ INVALID - Missing Title
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "",
    "status": "pending",
    "userId": 1
  }'
```

**Expected:** 400 Bad Request - "Title is required"

### ❌ INVALID - Missing Status
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Task",
    "status": "",
    "userId": 1
  }'
```

**Expected:** 400 Bad Request - "Status is required"

### ❌ INVALID - Missing User ID
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Task",
    "status": "pending"
  }'
```

**Expected:** 400 Bad Request - "User ID is required"

### ❌ INVALID - Invalid Status
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Task",
    "status": "invalid-status",
    "userId": 1
  }'
```

**Expected:** 400 Bad Request - "Invalid status: 'invalid-status'. Must be one of: pending, in-progress, completed"

### ❌ INVALID - Negative User ID
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Task",
    "status": "pending",
    "userId": -1
  }'
```

**Expected:** 400 Bad Request - "User ID must be positive"

### ❌ INVALID - Zero User ID
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Task",
    "status": "pending",
    "userId": 0
  }'
```

**Expected:** 400 Bad Request - "User ID must be positive"

### ❌ INVALID - Non-existent User ID
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Task",
    "status": "pending",
    "userId": 999
  }'
```

**Expected:** 400 Bad Request - "User with ID 999 not found"

### ❌ INVALID - Title Too Long (501 characters)
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d "{
    \"title\": \"$(printf 'A%.0s' {1..501})\",
    \"status\": \"pending\",
    \"userId\": 1
  }"
```

**Expected:** 400 Bad Request - "Title must not exceed 500 characters"

**Alternative (if printf doesn't work):**
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1",
    "status": "pending",
    "userId": 1
  }'
```

---

## 5. PUT /api/tasks/{id} (Task Update)

### ✅ VALID - Update Status Only
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "status": "completed"
  }'
```

**Expected:** 200 OK with updated task

### ✅ VALID - Update Title Only
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated authentication feature"
  }'
```

**Expected:** 200 OK with updated task

### ✅ VALID - Update User ID Only
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 2
  }'
```

**Expected:** 200 OK with updated task

### ✅ VALID - Update Multiple Fields
```bash
curl -X PUT http://localhost:8080/api/tasks/2 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Completely redesigned UI",
    "status": "completed",
    "userId": 1
  }'
```

**Expected:** 200 OK with updated task

### ✅ VALID - Empty Body (No Updates)
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{}'
```

**Expected:** 200 OK (task unchanged)

### ✅ VALID - Case Insensitive Status in Update
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "status": "IN-PROGRESS"
  }'
```

**Expected:** 200 OK (status normalized to "in-progress")

### ❌ INVALID - Non-existent Task ID
```bash
curl -X PUT http://localhost:8080/api/tasks/999 \
  -H "Content-Type: application/json" \
  -d '{
    "status": "completed"
  }'
```

**Expected:** 404 Not Found - "Task with ID 999 not found"

### ❌ INVALID - Whitespace-Only Title
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "    "
  }'
```

**Expected:** 400 Bad Request - "Title cannot be empty or whitespace-only"

### ❌ INVALID - Whitespace-Only Status
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "status": "   "
  }'
```

**Expected:** 400 Bad Request - "Status cannot be empty or whitespace-only"

### ❌ INVALID - Invalid Status in Update
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "status": "invalid"
  }'
```

**Expected:** 400 Bad Request - "Invalid status"

### ❌ INVALID - Negative User ID in Update
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "userId": -5
  }'
```

**Expected:** 400 Bad Request - "User ID must be positive"

### ❌ INVALID - Non-existent User ID in Update
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 999
  }'
```

**Expected:** 400 Bad Request - "User with ID 999 not found"

### ❌ INVALID - Title Too Long in Update
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1"
  }'
```

**Expected:** 400 Bad Request - "Title must not exceed 500 characters"

---

## 6. Formatting Tips

### Pretty Print JSON Output (if you have jq installed)
```bash
curl http://localhost:8080/api/users | jq
```

### See HTTP Status Code
```bash
curl -w "\nHTTP Status: %{http_code}\n" http://localhost:8080/api/users
```

### Verbose Output (see headers)
```bash
curl -v http://localhost:8080/api/users
```

### Silent Mode (no progress bar)
```bash
curl -s http://localhost:8080/api/users
```

---

## 7. Quick Test Script (Copy-Paste All)

### Comprehensive Happy Path Test
```bash
echo "=== 1. Health Check ==="
curl http://localhost:8080/health

echo -e "\n\n=== 2. Get All Users ==="
curl http://localhost:8080/api/users

echo -e "\n\n=== 3. Create New User ==="
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User","email":"testuser@example.com","role":"developer"}'

echo -e "\n\n=== 4. Create New Task ==="
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Test Task","status":"pending","userId":1}'

echo -e "\n\n=== 5. Update Task ==="
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"status":"completed"}'

echo -e "\n\n=== 6. Get All Tasks ==="
curl http://localhost:8080/api/tasks

echo -e "\n\n=== Done! ==="
```

### Comprehensive Error Test
```bash
echo "=== 1. Negative User ID ==="
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Test","status":"pending","userId":-1}'

echo -e "\n\n=== 2. Duplicate Email ==="
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Test","email":"john@example.com","role":"developer"}'

echo -e "\n\n=== 3. Invalid Email ==="
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Test","email":"not-an-email","role":"developer"}'

echo -e "\n\n=== 4. Whitespace Title ==="
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"    "}'

echo -e "\n\n=== 5. Non-existent Task ==="
curl -X PUT http://localhost:8080/api/tasks/999 \
  -H "Content-Type: application/json" \
  -d '{"status":"completed"}'

echo -e "\n\n=== Done! ==="
```

---

## 8. Testing Checklist

- [ ] Health endpoint responds
- [ ] Can get all users
- [ ] Can get user by ID
- [ ] Can create new user with valid data
- [ ] Creating user with duplicate email fails (400)
- [ ] Creating user with invalid email fails (400)
- [ ] Creating user with missing fields fails (400)
- [ ] Can create new task with valid data
- [ ] Creating task with negative userId fails (400)
- [ ] Creating task with non-existent userId fails (400)
- [ ] Creating task with invalid status fails (400)
- [ ] Can update task with partial data
- [ ] Updating task with whitespace-only values fails (400)
- [ ] Updating non-existent task fails (404)
- [ ] Can filter tasks by status
- [ ] Can filter tasks by userId
- [ ] Case-insensitive status/role works

---

## Notes

- All requests use `Content-Type: application/json` header
- Server runs on port 8080 by default
- Status values: `pending`, `in-progress`, `completed` (case-insensitive)
- Role values: `developer`, `designer`, `manager` (case-insensitive)
- Validation happens automatically before controller methods
- All errors return consistent JSON format with timestamp, status, error, message, path
