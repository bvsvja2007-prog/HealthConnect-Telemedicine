package com.healthconnect.practitioner;
import jakarta.persistence.*;
import java.time.*;
@Entity
@Table(name="practitioners")
public class Practitioner {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long practitionerId;
 private String name;
 private String specialization;
 private double consultationFee;
 private String availabilityStatus;
 @Column(unique = true)
 private String email;

 @com.fasterxml.jackson.annotation.JsonIgnore
 private String passwordHash;
 public Long getPractitionerId(){return practitionerId;}
 public void setPractitionerId(Long v){practitionerId=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getSpecialization(){return specialization;} public void setSpecialization(String v){specialization=v;}
 public double getConsultationFee(){return consultationFee;} public void setConsultationFee(double v){consultationFee=v;}
 public String getAvailabilityStatus(){return availabilityStatus;} public void setAvailabilityStatus(String v){availabilityStatus=v;}
 public String getEmail() {
	    return email;
	}

	public void setEmail(String email) {
	    this.email = email;
	}

	public String getPasswordHash() {
	    return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
	    this.passwordHash = passwordHash;
	}
}
