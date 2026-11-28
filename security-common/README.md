# HealthConnect Telemedicine Microservices (MVP)

## Stack
Java 17, Spring Boot 3.3.5, Spring Cloud 2023.0.3, Maven, MySQL, Spring Data JPA, Eureka, Spring Cloud Gateway, JWT.

## Applications and ports
- Eureka Server: 8761
- API Gateway: 8080 (the client entry point)
- Patient/Auth Service: 8081 (`patient_db`)
- Practitioner Service: 8082 (`practitioner_db`)
- Appointment Service: 8083 (`appointment_db`)
- Prescription Service: 8084 (`prescription_db`)

## 1. Requirements
Install JDK 17+, Maven 3.9+, Eclipse IDE, and MySQL 8+.

## 2. Create databases
Run in MySQL Workbench:
```sql
CREATE DATABASE patient_db;
CREATE DATABASE practitioner_db;
CREATE DATABASE appointment_db;
CREATE DATABASE prescription_db;
```
Update the username/password in each service's `src/main/resources/application.properties` if your MySQL credentials differ from `root` / `root`.

## 3. Import into Eclipse
1. Extract the ZIP.
2. In Eclipse choose **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `telemedicine-platform` folder and finish.
4. Wait for Maven dependencies to download. Ensure Eclipse is using JDK 17.

## 4. Start applications (in this order)
Run each `*Application.java` as **Run As → Java Application**:
1. `EurekaServerApplication`
2. `PatientServiceApplication`
3. `PractitionerServiceApplication`
4. `AppointmentServiceApplication`
5. `PrescriptionServiceApplication`
6. `ApiGatewayApplication`

Open `http://localhost:8761` to see registered services. Use the gateway at port 8080 for API calls.

## 5. Test with Postman
### Register a patient
`POST http://localhost:8080/auth/register`
```json
{"name":"Test Patient","email":"patient@example.com","password":"Pass123!"}
```
### Login and get JWT
`POST http://localhost:8080/auth/login`
```json
{"email":"patient@example.com","password":"Pass123!"}
```
Copy the `token` from the response.

For the endpoints below, add header:
`Authorization: Bearer YOUR_TOKEN`

### Add practitioner
`POST http://localhost:8080/practitioners`
```json
{"name":"Dr Demo","specialization":"General Medicine","consultationFee":500.0,"availabilityStatus":"AVAILABLE"}
```

### List practitioners
`GET http://localhost:8080/practitioners`

### Book appointment
`POST http://localhost:8080/appointments`
```json
{"patientId":1,"practitionerId":1,"appointmentTime":"2026-10-10T10:30:00","appointmentStatus":"BOOKED"}
```
Use a future appointment time in your local timezone.

### List appointments
`GET http://localhost:8080/appointments`

### Create prescription
`POST http://localhost:8080/prescriptions`
```json
{"appointmentId":1,"medicationDetails":"Example medication","instructions":"Follow clinician instructions","issuedDate":"2026-10-10"}
```
### Read prescriptions
`GET http://localhost:8080/prescriptions`

## Routes
- `/auth/**` → Patient/Auth Service (public for register/login)
- `/patients/**` → Patient Service (JWT required)
- `/practitioners/**` → Practitioner Service (JWT required)
- `/appointments/**` → Appointment Service (JWT required)
- `/prescriptions/**` → Prescription Service (JWT required)

## Notes / scope
This is a runnable academic MVP. JWT is checked at the API Gateway; do not expose service ports publicly in a production deployment. The services currently store separate databases and expose CRUD APIs. The appointment service stores the selected patient/practitioner IDs but does not yet perform distributed availability locking or real video calling. A real video consultation needs a provider such as WebRTC/Twilio/Zoom SDK. Passwords are BCrypt-hashed. Change `app.jwt.secret` before any non-local use.
