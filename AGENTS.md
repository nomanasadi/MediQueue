
# MediQueue - AI Development Instructions

## Project Information
MediQueue is a Real-Time Healthcare Queue Management System.

## Technology Stack
- Frontend: React.js
- Backend: Java Spring Boot
- Database: MySQL
- Security: Spring Security and JWT
- Real-time updates: WebSocket
- API communication: REST APIs

## Development Rules
1. Follow clean and maintainable code practices.
2. Use a layered Spring Boot architecture:
   - Controller
   - Service
   - Repository
   - Entity
   - DTO
3. Use meaningful class, method and variable names.
4. Validate all incoming API requests.
5. Handle exceptions properly.
6. Never expose passwords or sensitive information.
7. Use environment variables for credentials and API keys.
8. Write reusable React components.
9. Keep frontend and backend code organized.
10. Explain code changes before suggesting implementation.

## Important Project Rules
- Patients can book doctor appointments and diagnostic tests.
- Both booking types support payment integration.
- Generate digital queue tokens.
- Queue status should update in real time.
- Queue priority must not depend on payment amount.
- Keep the database design manageable, targeting 7–8 entities.
- Focus on a working MVP that can be completed in 15 days.

## AI Assistant Rules
- Do not generate the entire project at once.
- Work one module at a time.
- Explain code in beginner-friendly language.
- Do not modify unrelated files.
- Before changing existing code, understand its current implementation.
- Update docs/PROGRESS.md after completing each major module.
