# 🏥 HealthConnect – Multi-Vendor Telemedicine & Virtual Consultation Engine

## Project Overview

HealthConnect is a microservices-based telemedicine platform that connects patients with healthcare practitioners. It enables appointment booking, virtual consultations, digital prescriptions and patient care management through a unified web interface.

## Key Features

- Patient registration and login
- Doctor authentication
- JWT-based authentication
- Patient and doctor dashboards
- Practitioner search and appointment booking
- Appointment acceptance, rejection and completion
- Virtual video consultation using Jitsi Meet
- Digital prescription management
- Role-based access restrictions
- Centralized API routing and service discovery

## Technologies Used

- Java 17
- Spring Boot
- Spring Cloud
- Eureka Server
- API Gateway
- Spring Data JPA
- JWT Authentication
- MySQL
- Maven
- HTML, CSS and JavaScript
- Jitsi Meet
- Postman
- Eclipse IDE

## Microservices Architecture

| Service | Port | Purpose |
|---|---|---|
| Eureka Server | 8761 | Service discovery |
| API Gateway | 8080 | Centralized API routing |
| Patient Service | 8081 | Patient management |
| Practitioner Service | 8082 | Doctor management |
| Appointment Service | 8083 | Appointment management |
| Prescription Service | 8084 | Digital prescriptions |
| Security Common | — | Shared JWT utilities |

## System Workflow

1. Patient registers and logs in.
2. Patient selects a practitioner and books an appointment.
3. Doctor reviews and accepts the appointment.
4. Patient and doctor join a virtual consultation.
5. Doctor completes the appointment and issues a prescription.
6. Patient views the digital prescription.

## How to Run

1. Clone the repository.
2. Import the Maven projects into Eclipse.
3. Configure the required MySQL databases.
4. Set the DB_PASSWORD and JWT_SECRET environment variables.
5. Build the Maven project.
6. Start Eureka Server.
7. Start the four business microservices.
8. Start API Gateway.
9. Access the application at http://localhost:8080.

## Security

The application implements JWT authentication and role-based access restrictions. Database passwords and JWT secrets are configured using environment variables rather than publishing actual credentials.

## Future Enhancements

- Online payment integration
- Appointment notifications
- Secure private video meeting rooms
- Cloud deployment
- Advanced healthcare analytics

## Disclaimer

This project is developed for academic demonstration purposes. It is not intended for production healthcare use. Comprehensive security validation and private video consultation access control are required before real-world deployment.
