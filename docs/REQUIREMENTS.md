
# MediQueue - Project Requirements

## 1. Functional Requirements

### 1.1 Authentication
- Users can register and log in.
- Users can log out.
- System must support role-based access.
- Passwords must be securely stored.

### 1.2 Patient Module
- Patients can view available branches.
- Patients can view doctors and healthcare services.
- Patients can book doctor appointments.
- Patients can book diagnostic tests.
- Patients can view their booking history.
- Patients can cancel eligible bookings.

### 1.3 Appointment and Diagnostic Booking
- Patients can select a date and available slot.
- System must prevent duplicate slot bookings.
- Each booking must have a unique booking ID.
- Booking status must be maintained.

### 1.4 Payment Module
- Patients can pay for appointments and diagnostic tests.
- System must store payment details and payment status.
- Booking confirmation must depend on successful payment where payment is required.

### 1.5 Queue Management
- System must generate a digital token for eligible bookings.
- Patients can view their token number and queue status.
- Staff can call the next patient.
- Staff can update queue status.
- Queue status must support real-time updates.

### 1.6 Doctor and Staff Module
- Doctors can view their appointments.
- Staff can manage patient queues.
- Authorized staff can update booking and queue statuses.

### 1.7 Admin Module
- Admin can manage branches.
- Admin can manage doctors and staff.
- Admin can manage healthcare services.
- Admin can view bookings and basic reports.

### 1.8 Notifications
- Patients should receive booking confirmation.
- Patients should receive queue status updates.
- Notifications should be available within the application.

## 2. Non-Functional Requirements
- Security: Protect user data and APIs.
- Performance: APIs should respond efficiently.
- Reliability: Prevent duplicate bookings and tokens.
- Usability: Provide a simple and responsive interface.
- Maintainability: Follow layered architecture.
- Scalability: Keep modules independently manageable.

## 3. Business Rules
- Payment amount must not determine queue priority.
- Queue priority must follow transparent healthcare rules.
- Only authorized users can manage queues.
- A booking must not receive multiple active queue tokens.
- Payment status and booking status must be tracked separately.

## 4. MVP Scope
The first version will include:
- Patient registration and login.
- Doctor appointment booking.
- Diagnostic test booking.
- Payment integration.
- Digital token generation.
- Staff queue management.
- Real-time queue status.
- Basic admin dashboard.

## 5. Out of Scope for MVP
- Video consultations.
- Electronic medical records.
- Prescription management.
- Insurance claim processing.
- Advanced analytics.
