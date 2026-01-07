package edu.cjc.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.cjc.app.model.Login;
@Repository
public interface LoginRepository extends JpaRepository<Login, Integer>{

	Login findByUsernameAndPassword(String username, String password);

	
}
