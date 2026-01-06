package com.klef.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.model.Admin;
import com.klef.model.Student;
import com.klef.service.AdminService;

@RestController
@RequestMapping("adminapi")
public class AdminController 
{
	@Autowired
	private AdminService adminService;
	
	@PostMapping("/login")
	public ResponseEntity<?> checkadminlog(@RequestBody Admin a) {
		Admin admin = adminService.checkAdminLogin(a);
		
		if(admin != null) {
			
			return ResponseEntity.status(200).body(admin);
		}else {
			return ResponseEntity.status(401).body("Admin Login Failed");
		}
		
	}
	
	@PostMapping("/addstudent")
	public ResponseEntity<String> addStudent(@RequestBody Student s) 
	{
		
		try 
		{
			String msg = adminService.addstudent(s);
			return ResponseEntity.status(201).body("Student Added Sucessfully");
		} 
		catch (Exception e) 
		{
			return ResponseEntity.status(500).body(e.getMessage());
		}
	}
	@GetMapping("/viewall")
	public ResponseEntity<?> viewallstudents()
	{
		List<Student> students = adminService.viewAllStudents();
		if(students.size()>0) {
			return ResponseEntity.status(200).body(students);
		}else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Student Body Not Found"); //204 No content or Data not Found
		}
	}

}
