package edu.cjc.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.cjc.app.model.OrderRequest;
import edu.cjc.app.model.OrederIditem;

@Repository
public interface OrderRepo extends JpaRepository<OrderRequest, Integer> {

	
	

}
