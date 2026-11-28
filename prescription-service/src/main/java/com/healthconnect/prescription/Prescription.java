package com.healthconnect.prescription;
import jakarta.persistence.*;
import java.time.*;
@Entity
@Table(name="prescriptions")
public class Prescription {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long prescriptionId;
 private Long appointmentId;
 @Column(length=3000) private String medicationDetails;
 @Column(length=3000) private String instructions;
 private LocalDate issuedDate;
 public Long getPrescriptionId(){return prescriptionId;}
 public void setPrescriptionId(Long v){prescriptionId=v;}
 public Long getAppointmentId(){return appointmentId;} public void setAppointmentId(Long v){appointmentId=v;}
 public String getMedicationDetails(){return medicationDetails;} public void setMedicationDetails(String v){medicationDetails=v;}
 public String getInstructions(){return instructions;} public void setInstructions(String v){instructions=v;}
 public LocalDate getIssuedDate(){return issuedDate;} public void setIssuedDate(LocalDate v){issuedDate=v;}
}
