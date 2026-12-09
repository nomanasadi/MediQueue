
# MediQueue - System Architecture

## 1. Architecture Style

MediQueue follows a microservices-based architecture.

The system consists of:
- React Frontend
- API Gateway
- User Service
- Healthcare Service
- Payment Service
- MySQL Database
- External Payment Gateway
- WebSocket for real-time communication

## 2. High-Level Architecture

                    React Frontend
                          |
                          v
                     API Gateway
                          |
          ---------------------------------
          |               |               |
          v               v               v
      User Service   Healthcare Service  Payment Service
          |               |               |
          v               v               v
      User DB        Healthcare DB      Payment DB
                          |
                          v
                    WebSocket Server

Payment Service communicates with the external Payment Gateway.

## 3. Microservices and Responsibilities

### 3.1 API Gateway

Responsibilities:
- Acts as the single entry point for frontend requests.
- Routes requests to appropriate microservices.
- Applies common request filtering.
- Forwards authentication information where required.

### 3.2 User Service

Responsibilities:
- Patient registration.
- User login and logout.
- Authentication and authorization.
- JWT token generation and validation.
- Role-based access control.
- Doctor and staff account management.
- Password encryption using BCrypt.

Database:
- mediqueue_user_db

Tables:
- users

### 3.3 Healthcare Service

Responsibilities:
- Branch management.
- Healthcare service management.
- Doctor appointment booking.
- Diagnostic test booking.
- Booking management.
- Digital queue token generation.
- Queue management.
- Queue status tracking.
- Real-time queue updates using WebSocket.
- In-app notifications.

Database:
- mediqueue_healthcare_db

Tables:
- branches
- healthcare_services
- bookings
- queue_tokens
- notifications

### 3.4 Payment Service

Responsibilities:
- Initiate payments.
- Integrate with an external payment gateway.
- Verify payment transactions.
- Process payment gateway callbacks or webhooks.
- Maintain payment transaction records.
- Track payment status.
- Handle payment failures.
- Support basic refunds if time permits.

Database:
- mediqueue_payment_db

Tables:
- payments

## 4. Database Design Strategy

MediQueue uses one MySQL server with three logically separate databases.

### Database 1: mediqueue_user_db
- users

### Database 2: mediqueue_healthcare_db
- branches
- healthcare_services
- bookings
- queue_tokens
- notifications

### Database 3: mediqueue_payment_db
- payments

Total: 8 core entities.

Each microservice owns and manages its own database tables.

Avoid direct database access between microservices. Services should communicate through APIs.

## 5. Technology Stack

### Frontend
- React.js
- HTML
- CSS
- JavaScript
- Axios
- React Router

### Backend
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- Spring Cloud Gateway
- Spring WebSocket

### Database
- MySQL

### Security
- JWT
- BCrypt Password Encoder
- Role-Based Access Control

### Communication
- REST APIs
- WebSocket
- HTTP communication between microservices

### Payment
- External Payment Gateway
- Server-side payment verification
- Webhook integration

## 6. Service Communication

- React Frontend communicates with API Gateway through REST APIs.
- API Gateway routes requests to the appropriate service.
- User Service handles authentication and user-related operations.
- Healthcare Service manages bookings and queues.
- Healthcare Service communicates with Payment Service to initiate and verify payments.
- Payment Service communicates with the external payment gateway.
- Payment Service notifies Healthcare Service of verified payment outcomes through a secured API.
- Healthcare Service broadcasts queue updates to connected clients using WebSocket.

## 7. Appointment and Diagnostic Payment Workflow

1. Patient selects a doctor appointment or diagnostic test.
2. Healthcare Service creates a booking with PENDING_PAYMENT status.
3. Healthcare Service requests Payment Service to initiate payment.
4. Payment Service creates a payment transaction.
5. Patient completes payment through the external payment gateway.
6. Payment Service verifies the transaction using server-side verification or a verified webhook.
7. Payment Service records the final payment status.
8. Payment Service informs Healthcare Service about the verified payment result.
9. Healthcare Service confirms the booking after successful payment.
10. Healthcare Service generates a digital queue token when applicable.

Important:
- Never trust payment success reported only by the frontend.
- Failed payments must not result in confirmed bookings.
- Payment status and booking status must be maintained separately.
- Duplicate payment callbacks must not create duplicate confirmations or tokens.

## 8. Real-Time Queue Workflow

1. Patient receives a queue token after booking confirmation.
2. Patient views their token and current queue position.
3. Staff calls the next eligible patient.
4. Healthcare Service updates the queue status.
5. WebSocket broadcasts the updated queue information.
6. Patient sees the latest queue status without refreshing the page.

## 9. Security Architecture

- Use JWT-based authentication.
- Secure APIs using Spring Security.
- Implement role-based authorization.
- Store passwords using BCrypt.
- Validate all incoming requests.
- Protect service-to-service communication.
- Verify payment callbacks and webhooks.
- Never store card numbers, CVVs, or other sensitive payment credentials.
- Store secrets in environment variables.

## 10. Proposed Application Ports

| Application | Port |
|---|---:|
| React Frontend | 5173 |
| API Gateway | 8080 |
| User Service | 8081 |
| Healthcare Service | 8082 |
| Payment Service | 8083 |

## 11. Development Strategy

To complete the project within 15 days:

- Develop and test each microservice independently.
- Keep the initial architecture simple.
- Use REST APIs for service communication.
- Implement payment integration with a test/sandbox environment.
- Use WebSocket for real-time queue updates.
- Add Eureka service discovery only if time permits.
- Avoid unnecessary infrastructure and additional services.
- Prioritize a working end-to-end MVP.

## 12. Future Enhancements

- SMS and email notifications.
- Advanced analytics and reporting.
- Automated appointment reminders.
- Refund management.
- Doctor availability management.
- Improved monitoring and logging.
