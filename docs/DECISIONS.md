# MediQueue - Architecture and Design Decisions

## Decision 1: Healthcare-Only Scope
- MediQueue focuses only on healthcare facilities.
- Supports doctor appointments and diagnostic test bookings.
- Reason: Keep the MVP focused and achievable within 15 days.

## Decision 2: Microservices Architecture
Use four backend services:
- API Gateway
- User Service
- Healthcare Service
- Payment Service

Do not add more services unless necessary.

## Decision 3: Database Ownership
- User Service owns `mediqueue_user_db`.
- Healthcare Service owns `mediqueue_healthcare_db`.
- Payment Service owns `mediqueue_payment_db`.
- No cross-database foreign keys.
- Services communicate through REST APIs.

## Decision 4: User Roles
Use a single users table with these roles:
- PATIENT
- DOCTOR
- STAFF
- ADMIN

Do not create separate Doctor and Staff tables for the MVP.

## Decision 5: Booking Model
- Support CONSULTATION and DIAGNOSTIC bookings.
- `doctor_id` is nullable for diagnostic bookings.
- Booking status and payment status are maintained separately.

## Decision 6: Payment Integration
- Use a separate Payment Service.
- Start with the payment gateway sandbox environment.
- Verify payments on the backend or through authenticated webhooks.
- Never trust frontend payment-success callbacks alone.
- Never store card numbers or CVV.

## Decision 7: Queue Management
- Generate a queue token after booking confirmation.
- One booking can have at most one queue token.
- Queue priority must never depend on payment amount.
- Use WebSockets for real-time queue updates.

## Decision 8: MVP Constraints
- Target completion: 15 days.
- Prioritize a working end-to-end application.
- Keep the core entity count at 7.
- Advanced analytics, refunds and service discovery are optional future enhancements.

## Change Policy
Do not change these decisions without explaining the reason and updating this file.