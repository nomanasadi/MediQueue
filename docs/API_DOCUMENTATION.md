
# MediQueue - API Documentation

## 1. Base URL

All frontend requests go through:

http://localhost:8080

API Gateway routes requests to the appropriate microservice.

---

## 2. User Service APIs

Base path: /api/auth

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | /api/auth/register | Register patient | Public |
| POST | /api/auth/login | Login user | Public |
| GET | /api/auth/profile | Get logged-in user profile | Authenticated |
| GET | /api/users | Get all users | ADMIN |
| GET | /api/users/{id} | Get user by ID | ADMIN |

---

## 3. Healthcare Service APIs

### 3.1 Branch APIs

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | /api/branches | Create branch | ADMIN |
| GET | /api/branches | Get all branches | Public |
| GET | /api/branches/{id} | Get branch details | Public |
| PUT | /api/branches/{id} | Update branch | ADMIN |

### 3.2 Healthcare Service APIs

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | /api/services | Create healthcare service | ADMIN |
| GET | /api/services | Get all services | Public |
| GET | /api/services/{id} | Get service details | Public |
| GET | /api/services/branch/{branchId} | Get services by branch | Public |

### 3.3 Booking APIs

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | /api/bookings | Create booking | PATIENT |
| GET | /api/bookings/my | Get patient's bookings | PATIENT |
| GET | /api/bookings/{id} | Get booking details | Authorized |
| PUT | /api/bookings/{id}/cancel | Cancel booking | Authorized |
| GET | /api/bookings/doctor/{doctorId} | Get doctor bookings | DOCTOR |

### 3.4 Queue APIs

| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | /api/queue/{tokenId} | Get token details | Authorized |
| GET | /api/queue/branch/{branchId} | Get branch queue | STAFF |
| PUT | /api/queue/{tokenId}/call | Call next patient | STAFF |
| PUT | /api/queue/{tokenId}/start | Start consultation/test | STAFF |
| PUT | /api/queue/{tokenId}/complete | Complete token | STAFF |

### 3.5 Notification APIs

| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | /api/notifications | Get user notifications | Authenticated |
| PUT | /api/notifications/{id}/read | Mark notification as read | Authenticated |

---

## 4. Payment Service APIs

Base path: /api/payments

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | /api/payments/initiate | Initiate payment | PATIENT |
| GET | /api/payments/{id} | Get payment details | Authorized |
| GET | /api/payments/booking/{bookingId} | Get booking payment history | Authorized |
| POST | /api/payments/verify | Verify payment | Server-side |
| POST | /api/payments/webhook | Receive gateway callback | Payment Gateway |

Important:
- Payment verification must happen on the backend.
- Webhook requests must be verified.
- Never trust frontend payment-success messages.

---

## 5. WebSocket Communication

WebSocket endpoint:

/ws

Queue updates topic:

/topic/queue/{branchId}

Patient-specific notifications:

/user/queue/notifications

Events:
- TOKEN_CREATED
- PATIENT_CALLED
- QUEUE_UPDATED
- BOOKING_CONFIRMED
- BOOKING_CANCELLED

---

## 6. Authentication

Use JWT authentication.

Frontend sends the token in the Authorization header:

Authorization: Bearer <JWT_TOKEN>

Protected endpoints require a valid JWT.

---

## 7. Standard Response Format

Success response:

{
  "success": true,
  "message": "Booking created successfully",
  "data": {}
}

Error response:

{
  "success": false,
  "message": "Booking not found",
  "data": null
}

---

## 8. HTTP Status Codes

- 200 OK: Successful request.
- 201 CREATED: Resource created.
- 400 BAD REQUEST: Invalid request.
- 401 UNAUTHORIZED: Authentication required.
- 403 FORBIDDEN: Insufficient permissions.
- 404 NOT FOUND: Resource not found.
- 409 CONFLICT: Duplicate booking or unavailable slot.
- 500 INTERNAL SERVER ERROR: Unexpected server error.

---

## 9. Service Communication Rules

1. Frontend communicates only through API Gateway.
2. API Gateway routes requests to the correct service.
3. Healthcare Service communicates with Payment Service for payments.
4. Payment Service communicates with the external payment gateway.
5. Payment Service reports verified payment outcomes to Healthcare Service.
6. Healthcare Service manages queue updates through WebSocket.
7. All protected APIs must enforce authorization.
