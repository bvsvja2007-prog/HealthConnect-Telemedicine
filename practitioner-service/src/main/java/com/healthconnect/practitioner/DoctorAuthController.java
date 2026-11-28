package com.healthconnect.practitioner;

import com.healthconnect.security.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Map;

@RestController
@RequestMapping("/doctor-auth")
public class DoctorAuthController {

    private final PractitionerRepository repo;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    @Value("${app.jwt.secret}")
    private String secret;

    public DoctorAuthController(PractitionerRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody Map<String, String> body) {

        String email = body.get("email");
        String password = body.get("password");

        if (email == null || password == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Email and password required"));
        }

        Practitioner doctor = repo.findByEmail(email).orElse(null);

        if (doctor == null || doctor.getPasswordHash() == null
                || !encoder.matches(password, doctor.getPasswordHash())) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid email or password"));
        }

        String token = JwtUtil.createToken(
                "doctor:" + doctor.getPractitionerId(),
                secret, 3600000L);

        return ResponseEntity.ok(Map.of(
                "token", token,
                "tokenType", "Bearer",
                "role", "DOCTOR",
                "practitionerId", doctor.getPractitionerId(),
                "name", doctor.getName()
        ));
    }
}