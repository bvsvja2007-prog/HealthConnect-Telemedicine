
package com.healthconnect.appointment;

import com.healthconnect.security.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentRepository repo;

    @Value("${app.jwt.secret}")
    private String secret;

    public AppointmentController(AppointmentRepository repo) {
        this.repo = repo;
    }

    private Long doctorId(String auth) {
        try {
            if (auth == null || !auth.startsWith("Bearer "))
                return null;

            String subject = JwtUtil.getSubject(
                    auth.substring(7), secret);

            if (subject.startsWith("doctor:"))
                return Long.parseLong(subject.substring(7));

        } catch (Exception e) {
            return null;
        }

        return null;
    }

    @GetMapping
    public List<Appointment> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> one(
            @PathVariable("id") Long id) {

        Appointment a = repo.findById(id).orElse(null);

        if (a == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(a);
    }

    @PostMapping
    public ResponseEntity<?> create(
            @RequestBody Appointment value) {

        return ResponseEntity.status(201)
                .body(repo.save(value));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable("id") Long id,
            @RequestBody Appointment value) {

        if (!repo.existsById(id))
            return ResponseEntity.notFound().build();

        value.setAppointmentId(id);

        return ResponseEntity.ok(repo.save(value));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable("id") Long id) {

        if (!repo.existsById(id))
            return ResponseEntity.notFound().build();

        repo.deleteById(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/doctor/my")
    public ResponseEntity<?> doctorAppointments(
            @RequestHeader(value="Authorization",
                           required=false) String auth) {

        Long id = doctorId(auth);

        if (id == null)
            return ResponseEntity.status(403).build();

        return ResponseEntity.ok(
                repo.findByPractitionerId(id));
    }

    @GetMapping("/doctor/{id}")
    public ResponseEntity<?> doctorAppointment(
            @PathVariable("id") Long id,
            @RequestHeader(value="Authorization",
                           required=false) String auth) {

        Long doctor = doctorId(auth);

        if (doctor == null)
            return ResponseEntity.status(403).build();

        Appointment a = repo.findById(id).orElse(null);

        if (a == null)
            return ResponseEntity.notFound().build();

        if (!doctor.equals(a.getPractitionerId()))
            return ResponseEntity.status(403).build();

        return ResponseEntity.ok(a);
    }

    @PutMapping("/doctor/{id}/status")
    public ResponseEntity<?> updateStatus(
            @PathVariable("id") Long id,
            @RequestBody Map<String, String> body,
            @RequestHeader(value="Authorization",
                           required=false) String auth) {

        Long doctor = doctorId(auth);

        if (doctor == null)
            return ResponseEntity.status(403).build();

        Appointment a = repo.findById(id).orElse(null);

        if (a == null)
            return ResponseEntity.notFound().build();

        if (!doctor.equals(a.getPractitionerId()))
            return ResponseEntity.status(403).build();

        String status = body.get("status");

        if (!List.of("ACCEPTED", "REJECTED", "COMPLETED")
                .contains(status == null ? "" : status))
            return ResponseEntity.badRequest().build();

        a.setAppointmentStatus(status);

        return ResponseEntity.ok(repo.save(a));
    }
}
