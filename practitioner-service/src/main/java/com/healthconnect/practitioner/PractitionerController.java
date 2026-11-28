package com.healthconnect.practitioner;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/practitioners")
public class PractitionerController {
 private final PractitionerRepository repo;
 public PractitionerController(PractitionerRepository repo){this.repo=repo;}
 @GetMapping public List<Practitioner> all(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Practitioner> one(@PathVariable Long id){Practitioner value=repo.findById(id).orElse(null); if(value==null)return ResponseEntity.notFound().build(); return ResponseEntity.ok(value);}
 @PostMapping public ResponseEntity<Practitioner> create(@RequestBody Practitioner value){return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(value));}
 @PutMapping("/{id}") public ResponseEntity<Practitioner> update(@PathVariable Long id,@RequestBody Practitioner value){if(!repo.existsById(id))return ResponseEntity.notFound().build(); value.setPractitionerId(id); return ResponseEntity.ok(repo.save(value));}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
}
