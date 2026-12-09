# MediQueue

## Real-Time Healthcare Queue Management System

MediQueue is a healthcare management platform that allows patients to book doctor appointments and diagnostic tests online, make payments, and track their queue status in real time.

## Key Features

- Patient registration and login
- Role-based access for patients, doctors, staff and admins
- Doctor appointment booking
- Diagnostic test booking
- Online payment integration
- Digital queue token generation
- Real-time queue status updates
- Booking and payment history
- Notifications

## Technology Stack

### Frontend
- React.js
- HTML
- CSS
- JavaScript

### Backend
- Java
- Spring Boot
- Spring Security
- REST APIs
- WebSocket

### Database
- MySQL

### Architecture
- Microservices
- API Gateway
- User Service
- Healthcare Service
- Payment Service

## Database Design

The project uses three logical databases:

- mediqueue_user_db
- mediqueue_healthcare_db
- mediqueue_payment_db

## Project Structure

```text
MediQueue/
├── docs/
├── frontend/
├── backend/
├── AGENTS.md
├── README.md
└── .gitignore