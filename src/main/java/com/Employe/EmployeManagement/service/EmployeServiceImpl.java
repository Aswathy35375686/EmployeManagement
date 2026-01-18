package com.Employe.EmployeManagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Employe.EmployeManagement.enums.Status;
import com.Employe.EmployeManagement.model.Employe;
import com.Employe.EmployeManagement.repository.EmployeRepository;
@Service
public class EmployeServiceImpl implements EmployeService {
 
	
	@Autowired
	private EmployeRepository repository;
	@Override
	public Employe addEmploye(Employe employe) {
	     if (repository.findByEmail(employe.getEmail()).isPresent()) {
	            throw new RuntimeException("Email already exists");
	        }
	        employe.setStatus(Status.ACTIVE);
	        return repository.save(employe);
		
	}

	@Override
	public Employe getEmployeById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employe not found"));
	}

	@Override
	public List<Employe> getAllActiveEmployes() {
		 return repository.findByStatus(Status.ACTIVE);
		
	}

	@Override
	public Employe updateEmploye(int id, Employe updated) {
		   Employe emp = getEmployeById(id);
	        emp.setName(updated.getName());
	        emp.setDepartment(updated.getDepartment());
	        emp.setSalary(updated.getSalary());
	        return repository.save(emp);
	}

	@Override
	public void deleteEmploye(int id) {
		Employe emp = getEmployeById(id);
        emp.setStatus(Status.INACTIVE);   
        repository.save(emp);
		
	}

}
