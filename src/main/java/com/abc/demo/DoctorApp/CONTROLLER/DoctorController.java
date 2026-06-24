package com.abc.demo.DoctorApp.CONTROLLER;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abc.demo.DoctorApp.ENTITY.DoctorEntity;
import com.abc.demo.DoctorApp.SERVICE.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

//	collect the data from postman ==> create a method
	
	@Autowired
	DoctorService doctorService;
	
	@PostMapping("/create")
	public void recieveData(@RequestBody DoctorEntity doctorDetails)
	{
//		give these details to service layer
		System.out.println(doctorDetails.getDoctorName());
		System.out.println(doctorDetails.getDoctorId());
		System.out.println(doctorDetails.getDoctorAge());
		System.out.println(doctorDetails.getDoctorSalary());
		System.out.println(doctorDetails.getDoctorSpeciality());
	}
	
	

}