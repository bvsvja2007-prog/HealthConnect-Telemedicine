package com.healthconnect.appointment;
import jakarta.persistence.*;
import java.time.*;
@Entity
@Table(name="appointments")
public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long appointmentId;
 private Long patientId;
 private Long practitionerId;
 private LocalDateTime appointmentTime;
 private String appointmentStatus;
 @Column(length = 1000)
 private String reason;
 public Long getAppointmentId(){return appointmentId;}
 public void setAppointmentId(Long v){appointmentId=v;}
 public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
 public Long getPractitionerId(){return practitionerId;} public void setPractitionerId(Long v){practitionerId=v;}
 public LocalDateTime getAppointmentTime(){return appointmentTime;} public void setAppointmentTime(LocalDateTime v){appointmentTime=v;}
 public String getAppointmentStatus(){return appointmentStatus;} public void setAppointmentStatus(String v){appointmentStatus=v;}
 public String getReason() {
	    return reason;
	}

	public void setReason(String reason) {
	    this.reason = reason;
	}
}
