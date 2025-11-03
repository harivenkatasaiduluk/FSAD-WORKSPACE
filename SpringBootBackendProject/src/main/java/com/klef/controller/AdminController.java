package com.klef.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.model.Admin;
import com.klef.service.AdminService;

@RestController
@RequestMapping("adminapi")
public class AdminController 
{
	@Autowired
	private AdminService adminService;
	
	@PostMapping("/login")
	public String checkadminlog(@RequestBody Admin a) {
		Admin admin = adminService.checkAdminLogin(a);
		
		if(admin!=null) {
			return "Login Sucess";
		}else {
			return "Admin Login Fail";
		}
		
	}

}
