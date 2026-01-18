package com.Employe.EmployeManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Employe.EmployeManagement.model.Employe;
import com.Employe.EmployeManagement.service.EmployeService;

@RestController
@RequestMapping("/api/employe")
public class EmployeController {
	 @Autowired
	    private EmployeService service;
	 @PostMapping("/add")
	    public Employe addEmploye(@RequestBody Employe employe) {
	        return service.addEmploye(employe);
	    }
	 @GetMapping("/{id}")
	    public Employe getEmployeById(@PathVariable int id) {
	        return service.getEmployeById(id);
	    }
	   @GetMapping("/active")
	    public List<Employe> getAllActiveEmployes() {
	        return service.getAllActiveEmployes();
	    }
	   @PutMapping("/update/{id}")
	    public Employe updateEmploye(
	            @PathVariable int id,
	            @RequestBody Employe employe) {
	        return service.updateEmploye(id, employe);
	    }
	   @DeleteMapping("/delete/{id}")
	    public String deleteEmploye(@PathVariable int id) {
	        service.deleteEmploye(id);
	        return "Employe marked as INACTIVE";
	    }
}
