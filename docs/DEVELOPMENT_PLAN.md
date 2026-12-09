
# MediQueue - 15-Day Development Plan

## Project Goal
Build a working healthcare queue management MVP using React, Spring Boot, MySQL and microservices.

---

## Phase 1: Project Setup

### Day 1 - Environment and Project Setup
- Create Git repository.
- Create React frontend.
- Create Spring Boot projects.
- Configure MySQL.
- Configure project folders.
- Verify all applications run.

### Day 2 - User Service
- Create User entity.
- Configure MySQL connection.
- Implement User Repository.
- Implement User Service and Controller.
- Implement patient registration.
- Test APIs using Postman.

### Day 3 - Authentication and Security
- Implement login.
- Configure Spring Security.
- Implement JWT authentication.
- Implement BCrypt password hashing.
- Implement role-based authorization.
- Test protected APIs.

## Phase 2: Healthcare Service

### Day 4 - Healthcare Service Setup
- Create Healthcare Service project.
- Configure MySQL.
- Create Branch entity.
- Create HealthcareService entity.
- Implement CRUD APIs.

### Day 5 - Booking Management
- Create Booking entity.
- Implement appointment booking.
- Implement diagnostic booking.
- Implement booking cancellation.
- Add booking validation.
- Prevent duplicate slot bookings.

### Day 6 - Payment Service
- Create Payment Service project.
- Configure payment database.
- Create Payment entity.
- Implement payment initiation.
- Integrate payment gateway sandbox.
- Implement server-side payment verification.

### Day 7 - Service Integration
- Connect Healthcare Service with Payment Service.
- Implement payment success and failure handling.
- Confirm bookings after verified payment.
- Handle duplicate payment callbacks.
- Test complete booking-payment flow.

## Phase 3: Queue Management

### Day 8 - Digital Token Management
- Create QueueToken entity.
- Generate unique token numbers.
- Implement token status management.
- Connect tokens with confirmed bookings.

### Day 9 - Queue Operations
- Implement staff queue dashboard APIs.
- Implement call-next functionality.
- Implement start and complete operations.
- Implement queue priority rules.
- Test queue operations.

### Day 10 - Real-Time Communication
- Configure Spring WebSocket.
- Broadcast queue updates.
- Implement patient queue subscriptions.
- Test real-time updates.

## Phase 4: Frontend Development

### Day 11 - React Setup and Authentication
- Configure React Router.
- Create login and registration pages.
- Implement API integration.
- Store and send authentication tokens securely.
- Implement protected routes.

### Day 12 - Patient Dashboard
- Create patient dashboard.
- Display branches and services.
- Implement appointment booking.
- Implement diagnostic booking.
- Integrate payment flow.

### Day 13 - Queue and Staff Dashboard
- Display digital queue tokens.
- Display live queue status.
- Implement staff dashboard.
- Integrate WebSocket updates.
- Implement notification display.

## Phase 5: Final Integration

### Day 14 - API Gateway and Admin Dashboard
- Configure Spring Cloud Gateway.
- Route requests to all services.
- Configure CORS.
- Implement admin dashboard.
- Test role-based access.

### Day 15 - Testing and Deployment Preparation
- Test complete application workflow.
- Fix frontend and backend bugs.
- Test payment success and failure.
- Test real-time queue updates.
- Verify security and validations.
- Update README and project documentation.
- Prepare project demonstration.

---

## Daily Development Rules

1. Complete one major task at a time.
2. Test every API before moving forward.
3. Commit working code to Git regularly.
4. Update PROGRESS.md daily.
5. Record important design decisions in DECISIONS.md.
6. Do not add unnecessary features.
7. Understand every piece of code before using it.

## MVP Completion Criteria

- Patient registration and login work.
- Appointment and diagnostic bookings work.
- Payment integration works in sandbox mode.
- Digital tokens are generated.
- Staff can manage queues.
- Patients receive real-time queue updates.
- Admin can manage branches and services.
- All four backend services communicate successfully.
