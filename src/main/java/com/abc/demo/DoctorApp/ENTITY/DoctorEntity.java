package com.abc.demo.DoctorApp.ENTITY;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "doctors")
public class DoctorEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int doctorId;
	
	@NotBlank
	@Size(
			min = 3, 
			max = 50, 
			message = "please enter min 3 "
					+ "characters and maximum 50 characters")
	private String doctorName;
	
	
	@NotBlank
	@Min(value = 25, message = "minimum age required is 25 years")
	@Max(value = 60, message = "maximum age is up to 60 years")
	private int doctorAge;
	
	@NotBlank
	private String doctorSpeciality;
	
	@NotBlank
	private int doctorSalary;
	
	public DoctorEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DoctorEntity(int doctorId, String doctorName, int doctorAge, String doctorSpeciality, int doctorSalary) {
		super();
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.doctorAge = doctorAge;
		this.doctorSpeciality = doctorSpeciality;
		this.doctorSalary = doctorSalary;
	}
	public int getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public int getDoctorAge() {
		return doctorAge;
	}
	public void setDoctorAge(int doctorAge) {
		this.doctorAge = doctorAge;
	}
	public String getDoctorSpeciality() {
		return doctorSpeciality;
	}
	public void setDoctorSpeciality(String doctorSpeciality) {
		this.doctorSpeciality = doctorSpeciality;
	}
	public int getDoctorSalary() {
		return doctorSalary;
	}
	public void setDoctorSalary(int doctorSalary) {
		this.doctorSalary = doctorSalary;
	}
	
	

}
