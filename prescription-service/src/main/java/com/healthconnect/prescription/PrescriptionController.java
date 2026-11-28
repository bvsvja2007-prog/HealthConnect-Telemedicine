package com.healthconnect.prescription;

import com.healthconnect.security.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/prescriptions")
public class PrescriptionController {

    private final PrescriptionRepository repo;

    private final RestTemplate rest = new RestTemplate();

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.appointment.url}")
    private String appointmentUrl;

    public PrescriptionController(PrescriptionRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Prescription> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> one(@PathVariable Long id) {

        Prescription p = repo.findById(id).orElse(null);

        if (p == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(p);
    }

    @PostMapping("/doctor/create")
    public ResponseEntity<?> doctorCreate(
            @RequestBody Prescription value,
            @RequestHeader(value="Authorization",
                           required=false) String auth) {

        try {
            if (auth == null || !auth.startsWith("Bearer "))
                return ResponseEntity.status(401).build();

            String subject = JwtUtil.getSubject(
                    auth.substring(7), secret);

            if (!subject.startsWith("doctor:"))
                return ResponseEntity.status(403).build();

        } catch (Exception e) {
            return ResponseEntity.status(401).build();
        }

        if (value.getAppointmentId() == null ||
            value.getMedicationDetails() == null ||
            value.getMedicationDetails().trim().isEmpty())
            return ResponseEntity.badRequest().build();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", auth);

        try {
            rest.exchange(
                appointmentUrl + "/appointments/doctor/"
                    + value.getAppointmentId(),
                HttpMethod.GET,
                new HttpEntity<Void>(headers),
                String.class
            );

        } catch (RestClientException e) {
            return ResponseEntity.status(403)
                    .body("Appointment could not be verified");
        }

        value.setPrescriptionId(null);
        value.setIssuedDate(LocalDate.now());

        return ResponseEntity.status(201)
                .body(repo.save(value));
    }

    @PostMapping
    public ResponseEntity<?> create(
            @RequestBody Prescription value) {

        return ResponseEntity.status(403).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody Prescription value) {

        return ResponseEntity.status(403).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        return ResponseEntity.status(403).build();
    }
}