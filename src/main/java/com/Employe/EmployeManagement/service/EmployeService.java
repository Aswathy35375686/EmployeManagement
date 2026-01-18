package com.Employe.EmployeManagement.service;

import java.util.List;

import com.Employe.EmployeManagement.model.Employe;

public interface EmployeService {
	
	Employe addEmploye(Employe employe);

    Employe getEmployeById(int id);

    List<Employe> getAllActiveEmployes();

    Employe updateEmploye(int id, Employe employe);

    void deleteEmploye(int id);
}
