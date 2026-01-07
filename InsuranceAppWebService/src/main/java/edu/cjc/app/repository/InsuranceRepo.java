package edu.cjc.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.cjc.app.model.Insurance;

@Repository
public interface InsuranceRepo extends JpaRepository<Insurance, Integer>{
	

}
