package com.healthconnect.patient;
import jakarta.persistence.*;
@Entity
@Table(name="patients")
public class Patient {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long patientId;
 private String name;
 @Column(unique=true, nullable=false) private String email;
 @Column(nullable=false) private String password;
 @Column(length=2000) private String medicalHistorySummary;
 public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getMedicalHistorySummary(){return medicalHistorySummary;} public void setMedicalHistorySummary(String v){medicalHistorySummary=v;}
}
