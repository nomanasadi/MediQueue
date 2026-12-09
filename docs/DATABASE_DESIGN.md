
# MediQueue - Database Design

## 1. Overview

MediQueue uses MySQL with three separate databases.

Total core entities: 7.

### Database Distribution

1. User Service: mediqueue_user_db
2. Healthcare Service: mediqueue_healthcare_db
3. Payment Service: mediqueue_payment_db

---

## 2. User Service Database

Database: mediqueue_user_db

### Entity 1: User

Stores patients, doctors, staff and administrators.

| Column | Data Type | Constraint |
|---|---|---|
| id | BIGINT | Primary Key, Auto Increment |
| full_name | VARCHAR(100) | NOT NULL |
| email | VARCHAR(150) | UNIQUE, NOT NULL |
| password | VARCHAR(255) | NOT NULL |
| phone | VARCHAR(15) | |
| role | VARCHAR(20) | NOT NULL |
| created_at | DATETIME | |

Roles:
- PATIENT
- DOCTOR
- STAFF
- ADMIN

---

## 3. Healthcare Service Database

Database: mediqueue_healthcare_db

### Entity 2: Branch

Stores healthcare facility branch information.

| Column | Data Type | Constraint |
|---|---|---|
| id | BIGINT | Primary Key, Auto Increment |
| name | VARCHAR(100) | NOT NULL |
| address | VARCHAR(255) | NOT NULL |
| phone | VARCHAR(15) | |
| status | VARCHAR(20) | |

### Entity 3: HealthcareService

Stores consultation and diagnostic services offered by a branch.

| Column | Data Type | Constraint |
|---|---|---|
| id | BIGINT | Primary Key, Auto Increment |
| name | VARCHAR(100) | NOT NULL |
| type | VARCHAR(30) | NOT NULL |
| description | VARCHAR(255) | |
| price | DECIMAL(10,2) | NOT NULL |
| branch_id | BIGINT | NOT NULL |

Service types:
- CONSULTATION
- DIAGNOSTIC

Examples:
- General Physician Consultation
- Cardiologist Consultation
- Blood Test
- X-Ray

### Entity 4: Booking

Stores doctor appointments and diagnostic test bookings.

| Column | Data Type | Constraint |
|---|---|---|
| id | BIGINT | Primary Key, Auto Increment |
| patient_id | BIGINT | NOT NULL |
| doctor_id | BIGINT | NULL for diagnostic bookings |
| healthcare_service_id | BIGINT | NOT NULL |
| branch_id | BIGINT | NOT NULL |
| booking_date | DATE | NOT NULL |
| time_slot | VARCHAR(30) | NOT NULL |
| booking_status | VARCHAR(30) | NOT NULL |
| created_at | DATETIME | |

Important:
- patient_id references a patient in User Service.
- doctor_id references a doctor in User Service.
- doctor_id can be NULL for diagnostic bookings.
- healthcare_service_id references HealthcareService.
- branch_id references Branch.
- User IDs are service-level references, not cross-database foreign keys.

Booking statuses:
- PENDING_PAYMENT
- CONFIRMED
- CANCELLED
- COMPLETED

### Entity 5: QueueToken

Stores digital queue token information for confirmed bookings.

| Column | Data Type | Constraint |
|---|---|---|
| id | BIGINT | Primary Key, Auto Increment |
| booking_id | BIGINT | UNIQUE, NOT NULL |
| token_number | INT | NOT NULL |
| queue_status | VARCHAR(30) | NOT NULL |
| priority_level | INT | DEFAULT 0 |
| created_at | DATETIME | |

Queue statuses:
- WAITING
- CALLED
- IN_PROGRESS
- COMPLETED
- SKIPPED

Important:
- One booking can have at most one queue token.
- Tokens should be generated after booking confirmation.
- Priority must follow transparent healthcare rules.
- Payment amount must never determine queue priority.

### Entity 6: Notification

Stores in-app notifications for users.

| Column | Data Type | Constraint |
|---|---|---|
| id | BIGINT | Primary Key, Auto Increment |
| user_id | BIGINT | NOT NULL |
| message | VARCHAR(255) | NOT NULL |
| type | VARCHAR(30) | |
| is_read | BOOLEAN | DEFAULT FALSE |
| created_at | DATETIME | |

Important:
- user_id references a User Service user.
- Notifications may include booking confirmation, payment updates and queue updates.

---

## 4. Payment Service Database

Database: mediqueue_payment_db

### Entity 7: Payment

Stores payment transactions for appointments and diagnostic bookings.

| Column | Data Type | Constraint |
|---|---|---|
| id | BIGINT | Primary Key, Auto Increment |
| booking_id | BIGINT | NOT NULL |
| transaction_id | VARCHAR(150) | UNIQUE |
| amount | DECIMAL(10,2) | NOT NULL |
| payment_method | VARCHAR(30) | |
| payment_status | VARCHAR(30) | NOT NULL |
| created_at | DATETIME | |

Payment statuses:
- INITIATED
- SUCCESS
- FAILED
- REFUNDED

Important:
- booking_id references a booking in Healthcare Service.
- It is not a cross-database foreign key.
- One booking can have multiple payment attempts.
- Each payment attempt must have its own transaction record.
- Payment status must be verified server-side.

---

## 5. Entity Relationships

1. One Branch can have many HealthcareServices.
2. One Branch can have many Bookings.
3. One HealthcareService can have many Bookings.
4. One Patient can have many Bookings.
5. One Doctor can have many Bookings.
6. One Booking can have one QueueToken.
7. One User can have many Notifications.
8. One Booking can have multiple Payment attempts.

---

## 6. Microservice Database Ownership

### User Service
Database: mediqueue_user_db

Tables:
- users

### Healthcare Service
Database: mediqueue_healthcare_db

Tables:
- branches
- healthcare_services
- bookings
- queue_tokens
- notifications

### Payment Service
Database: mediqueue_payment_db

Tables:
- payments

---

## 7. Important Database Rules

1. Each microservice owns its database tables.
2. Do not create cross-database foreign keys.
3. Communicate between microservices using REST APIs.
4. Prevent duplicate slot bookings.
5. Generate queue tokens only after booking confirmation.
6. Prevent duplicate tokens for the same booking.
7. Payment status and booking status must be maintained separately.
8. Verify payment transactions through the payment gateway.
9. Never store card numbers or CVV details.
10. Queue priority must not depend on payment amount.

---

## 8. Future Improvements

- Doctor availability and scheduling.
- Diagnostic test result management.
- Advanced payment reconciliation.
- Refund management.
- Appointment rescheduling.
