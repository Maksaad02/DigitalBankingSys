# Postman Collection for Digital Banking Microservices

## Base URLs

### Through Gateway (Recommended)
- **Gateway URL**: `http://localhost:8080`

### Direct Service URLs
- **Account Service**: `http://localhost:8081`
- **Transaction Service**: `http://localhost:8082`
- **Discovery Service (Eureka Dashboard)**: `http://localhost:8761`

---

## Account Service Endpoints

### 1. Create Account (POST)
**URL (Gateway)**: `POST http://localhost:8080/accounts`
**URL (Direct)**: `POST http://localhost:8081/accounts`

**Headers**:
```
Content-Type: application/json
```

**Request Body**:
```json
{
  "customerName": "John Doe",
  "balance": 10000.00,
  "currency": "USD"
}
```

**Sample Requests**:
```json
// Account 1
{
  "customerName": "Alice Smith",
  "balance": 5000.00,
  "currency": "USD"
}

// Account 2
{
  "customerName": "Bob Johnson",
  "balance": 3000.00,
  "currency": "USD"
}

// Account 3 (EUR)
{
  "customerName": "Charlie Brown",
  "balance": 2000.00,
  "currency": "EUR"
}
```

**Response** (201 Created):
```json
{
  "id": 1,
  "customerName": "John Doe",
  "balance": 10000.00,
  "currency": "USD",
  "createdAt": "2025-11-26"
}
```

---

### 2. Get Account by ID (GET)
**URL (Gateway)**: `GET http://localhost:8080/accounts/{id}`
**URL (Direct)**: `GET http://localhost:8081/accounts/{id}`

**Example**:
```
GET http://localhost:8080/accounts/1
```

**Response** (200 OK):
```json
{
  "id": 1,
  "customerName": "John Doe",
  "balance": 10000.00,
  "currency": "USD",
  "createdAt": "2025-11-26"
}
```

---

### 3. Get All Accounts (GET)
**URL (Gateway)**: `GET http://localhost:8080/accounts`
**URL (Direct)**: `GET http://localhost:8081/accounts`

**Response** (200 OK):
```json
{
  "_embedded": {
    "accounts": [
      {
        "id": 1,
        "customerName": "Alice Smith",
        "balance": 5000.00,
        "currency": "USD",
        "createdAt": "2025-11-26"
      },
      {
        "id": 2,
        "customerName": "Bob Johnson",
        "balance": 3000.00,
        "currency": "USD",
        "createdAt": "2025-11-26"
      }
    ]
  }
}
```

---

### 4. Update Account (PUT)
**URL (Gateway)**: `PUT http://localhost:8080/accounts/{id}`
**URL (Direct)**: `PUT http://localhost:8081/accounts/{id}`

**Headers**:
```
Content-Type: application/json
```

**Request Body**:
```json
{
  "customerName": "John Doe Updated",
  "balance": 15000.00,
  "currency": "USD"
}
```

**Example**:
```
PUT http://localhost:8080/accounts/1
```

**Response** (200 OK):
```json
{
  "id": 1,
  "customerName": "John Doe Updated",
  "balance": 15000.00,
  "currency": "USD",
  "createdAt": "2025-11-26"
}
```

---

## Transaction Service Endpoints

### 1. Transfer Funds (POST)
**URL (Gateway)**: `POST http://localhost:8080/transactions/transfer`
**URL (Direct)**: `POST http://localhost:8082/transactions/transfer`

**Headers**:
```
Content-Type: application/json
```

**Request Body**:
```json
{
  "sourceAccountId": 1,
  "destinationAccountId": 2,
  "amount": 500.00
}
```

**Sample Transfer Requests**:
```json
// Transfer 500 USD from Account 1 to Account 2
{
  "sourceAccountId": 1,
  "destinationAccountId": 2,
  "amount": 500.00
}

// Transfer 1000 USD from Account 1 to Account 2
{
  "sourceAccountId": 1,
  "destinationAccountId": 2,
  "amount": 1000.00
}

// Transfer 200 USD from Account 2 to Account 1
{
  "sourceAccountId": 2,
  "destinationAccountId": 1,
  "amount": 200.00
}
```

**Response** (201 Created):
```json
{
  "id": 1,
  "sourceAccountId": 1,
  "destinationAccountId": 2,
  "amount": 500.00,
  "timestamp": "2025-11-26T21:30:45.123"
}
```

**Error Responses**:
- **400 Bad Request**: Invalid request (same account, negative amount, insufficient balance, currency mismatch)
- **500 Internal Server Error**: Server error

---

### 2. Get All Transactions (GET)
**URL (Gateway)**: `GET http://localhost:8080/transactions`
**URL (Direct)**: `GET http://localhost:8082/transactions`

**Response** (200 OK):
```json
[
  {
    "id": 1,
    "sourceAccountId": 1,
    "destinationAccountId": 2,
    "amount": 500.00,
    "timestamp": "2025-11-26T21:30:45.123"
  },
  {
    "id": 2,
    "sourceAccountId": 2,
    "destinationAccountId": 1,
    "amount": 200.00,
    "timestamp": "2025-11-26T21:35:12.456"
  }
]
```

---

### 3. Get Transaction by ID (GET)
**URL (Gateway)**: `GET http://localhost:8080/transactions/{id}`
**URL (Direct)**: `GET http://localhost:8082/transactions/{id}`

**Example**:
```
GET http://localhost:8080/transactions/1
```

**Response** (200 OK):
```json
{
  "id": 1,
  "sourceAccountId": 1,
  "destinationAccountId": 2,
  "amount": 500.00,
  "timestamp": "2025-11-26T21:30:45.123"
}
```

---

## Testing Workflow

### Step 1: Create Accounts
1. Create Account 1:
   ```json
   POST http://localhost:8080/accounts
   {
     "customerName": "Alice Smith",
     "balance": 10000.00,
     "currency": "USD"
   }
   ```
   **Note the returned `id` (e.g., 1)**

2. Create Account 2:
   ```json
   POST http://localhost:8080/accounts
   {
     "customerName": "Bob Johnson",
     "balance": 5000.00,
     "currency": "USD"
   }
   ```
   **Note the returned `id` (e.g., 2)**

### Step 2: Verify Accounts
```
GET http://localhost:8080/accounts/1
GET http://localhost:8080/accounts/2
```

### Step 3: Transfer Funds
```json
POST http://localhost:8080/transactions/transfer
{
  "sourceAccountId": 1,
  "destinationAccountId": 2,
  "amount": 1000.00
}
```

### Step 4: Verify Transfer
- Check updated balances:
  ```
  GET http://localhost:8080/accounts/1  (should be 9000.00)
  GET http://localhost:8080/accounts/2  (should be 6000.00)
  ```
- Check transaction record:
  ```
  GET http://localhost:8080/transactions/1
  ```

### Step 5: View All Transactions
```
GET http://localhost:8080/transactions
```

---

## Error Scenarios to Test

### 1. Insufficient Balance
```json
POST http://localhost:8080/transactions/transfer
{
  "sourceAccountId": 1,
  "destinationAccountId": 2,
  "amount": 50000.00
}
```
**Expected**: 400 Bad Request

### 2. Same Source and Destination
```json
POST http://localhost:8080/transactions/transfer
{
  "sourceAccountId": 1,
  "destinationAccountId": 1,
  "amount": 100.00
}
```
**Expected**: 400 Bad Request

### 3. Currency Mismatch
Create accounts with different currencies, then try to transfer:
```json
POST http://localhost:8080/transactions/transfer
{
  "sourceAccountId": 1,  // USD
  "destinationAccountId": 3,  // EUR
  "amount": 100.00
}
```
**Expected**: 400 Bad Request

### 4. Negative Amount
```json
POST http://localhost:8080/transactions/transfer
{
  "sourceAccountId": 1,
  "destinationAccountId": 2,
  "amount": -100.00
}
```
**Expected**: 400 Bad Request

### 5. Account Not Found
```json
POST http://localhost:8080/transactions/transfer
{
  "sourceAccountId": 999,
  "destinationAccountId": 2,
  "amount": 100.00
}
```
**Expected**: 400 Bad Request

---

## Postman Environment Variables

Create a Postman environment with these variables:

```
base_url_gateway: http://localhost:8080
base_url_account: http://localhost:8081
base_url_transaction: http://localhost:8082
eureka_dashboard: http://localhost:8761
```

Then use in requests:
- `{{base_url_gateway}}/accounts`
- `{{base_url_gateway}}/transactions/transfer`

---

## Quick Test Script

### Complete Test Flow:
1. **Create Account 1**: `POST /accounts` → Save `id` as `account1_id`
2. **Create Account 2**: `POST /accounts` → Save `id` as `account2_id`
3. **Get Account 1**: `GET /accounts/{{account1_id}}`
4. **Get Account 2**: `GET /accounts/{{account2_id}}`
5. **Transfer Funds**: `POST /transactions/transfer` with `account1_id` and `account2_id`
6. **Verify Transfer**: `GET /accounts/{{account1_id}}` and `GET /accounts/{{account2_id}}`
7. **Get Transaction**: `GET /transactions/1`
8. **Get All Transactions**: `GET /transactions`

---

## Notes

- All dates are in format: `YYYY-MM-DD` (for accounts) or `YYYY-MM-DDTHH:mm:ss.SSS` (for transactions)
- Currency should be 3-letter ISO code (USD, EUR, GBP, etc.)
- Amounts are in `Double` format (e.g., `1000.00`)
- Account IDs are auto-generated by the database
- Transaction IDs are auto-generated by the database

