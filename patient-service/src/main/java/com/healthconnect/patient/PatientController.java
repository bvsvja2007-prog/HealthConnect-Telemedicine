package com.healthconnect.patient;
import com.healthconnect.security.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;
import java.util.*;
@RestController
@RequestMapping("/patients")
public class PatientController {
 private final PatientRepository repo;
 @Value("${app.jwt.secret}") private String secret;
 private final RestTemplate rest = new RestTemplate();
 public PatientController(PatientRepository repo){this.repo=repo;}
 private String subject(String auth){try{return auth!=null && auth.startsWith("Bearer ")?JwtUtil.getSubject(auth.substring(7),secret):null;}catch(Exception e){return null;}}
 private Patient me(String auth){String s=subject(auth);return s==null||s.startsWith("doctor:")?null:repo.findByEmail(s).orElse(null);}
 @GetMapping public ResponseEntity<?> all(@RequestHeader(value="Authorization",required=false) String auth){Patient p=me(auth);return p==null?ResponseEntity.status(403).build():ResponseEntity.ok(List.of(safe(p)));}
 @GetMapping("/me") public ResponseEntity<?> profile(@RequestHeader(value="Authorization",required=false) String auth){Patient p=me(auth);return p==null?ResponseEntity.status(403).build():ResponseEntity.ok(safe(p));}
 @GetMapping("/{id}") public ResponseEntity<?> one(@PathVariable("id") Long id,@RequestHeader(value="Authorization",required=false) String auth){Patient p=me(auth);return p==null||!id.equals(p.getPatientId())?ResponseEntity.status(403).build():ResponseEntity.ok(safe(p));}
 @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable("id") Long id,@RequestBody Patient input,@RequestHeader(value="Authorization",required=false) String auth){Patient p=me(auth);if(p==null||!id.equals(p.getPatientId()))return ResponseEntity.status(403).build();if(input.getName()!=null)p.setName(input.getName());if(input.getMedicalHistorySummary()!=null)p.setMedicalHistorySummary(input.getMedicalHistorySummary());return ResponseEntity.ok(safe(repo.save(p)));}
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable("id") Long id){return ResponseEntity.status(403).build();}
 @GetMapping("/doctor/appointment/{id}") public ResponseEntity<?> doctorPatient(@PathVariable("id") Long id,@RequestHeader(value="Authorization",required=false) String auth){String s=subject(auth);if(s==null||!s.startsWith("doctor:"))return ResponseEntity.status(403).build();HttpHeaders h=new HttpHeaders();h.set("Authorization",auth);try{Map<?,?> a=rest.exchange("http://localhost:8083/appointments/doctor/"+id,HttpMethod.GET,new HttpEntity<Void>(h),Map.class).getBody();if(a==null||!(a.get("patientId") instanceof Number n))return ResponseEntity.status(403).build();Patient p=repo.findById(n.longValue()).orElse(null);return p==null?ResponseEntity.notFound().build():ResponseEntity.ok(Map.of("patientId",p.getPatientId(),"name",p.getName()));}catch(RestClientException e){return ResponseEntity.status(403).build();}}
 private Map<String,Object> safe(Patient p){Map<String,Object> m=new LinkedHashMap<>();m.put("patientId",p.getPatientId());m.put("name",p.getName());m.put("email",p.getEmail());m.put("medicalHistorySummary",p.getMedicalHistorySummary());return m;}
}
