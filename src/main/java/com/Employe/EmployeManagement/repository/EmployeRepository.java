package com.Employe.EmployeManagement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Employe.EmployeManagement.enums.Status;
import com.Employe.EmployeManagement.model.Employe;

public interface EmployeRepository  extends JpaRepository<Employe,Integer>{
	  Optional<Employe> findByEmail(String email);

	    List<Employe> findByStatus(Status status);

}
