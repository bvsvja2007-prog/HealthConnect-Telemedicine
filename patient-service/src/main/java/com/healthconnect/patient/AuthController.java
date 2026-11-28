package com.healthconnect.patient;
import com.healthconnect.security.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/auth")
public class AuthController {
 private final PatientRepository repo; private final PasswordEncoder encoder;
 @Value("${app.jwt.secret}") private String secret;
 @Value("${app.jwt.expiration-ms}") private long expiration;
 public AuthController(PatientRepository repo, PasswordEncoder encoder){this.repo=repo;this.encoder=encoder;}
 @PostMapping("/register")
 public ResponseEntity<?> register(@RequestBody Patient patient){
  if(patient.getEmail()==null || patient.getPassword()==null || patient.getName()==null)
   return ResponseEntity.badRequest().body(Map.of("error","name, email and password are required"));
  if(repo.existsByEmail(patient.getEmail())) return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error","email already registered"));
  patient.setPassword(encoder.encode(patient.getPassword()));
  patient.setMedicalHistorySummary(patient.getMedicalHistorySummary()==null?"":patient.getMedicalHistorySummary());
  Patient saved=repo.save(patient);
  return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("patientId",saved.getPatientId(),"name",saved.getName(),"email",saved.getEmail()));
 }
 @PostMapping("/login")
 public ResponseEntity<?> login(@RequestBody Map<String,String> body){
  String email=body.get("email"), password=body.get("password");
  if(email==null || password==null) return ResponseEntity.badRequest().body(Map.of("error","email and password are required"));
  return repo.findByEmail(email).filter(p->encoder.matches(password,p.getPassword()))
   .<ResponseEntity<?>>map(p->ResponseEntity.ok(Map.of("token",JwtUtil.createToken(email,secret,expiration),"tokenType","Bearer","expiresInMs",expiration)))
   .orElseGet(()->ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error","invalid email or password")));
 }
}
