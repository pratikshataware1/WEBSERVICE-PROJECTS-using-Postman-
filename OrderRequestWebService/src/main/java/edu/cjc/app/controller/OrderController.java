package edu.cjc.app.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import edu.cjc.app.model.OrderRequest;
import edu.cjc.app.servicei.OrderServicei;

@RestController


public class OrderController {
	
	@Autowired
	OrderServicei osi;
	
	
	@PostMapping("save")
	public OrderRequest Saving(@RequestBody OrderRequest or) {
		
	return 	osi.saveOrder(or);
		
	}
	
	@GetMapping("getall")
	public List<OrderRequest> getAll() {
		return osi.getAllOrder();
		
		
	}
	@DeleteMapping("/deletebyid/{id}")
	public String   delete(@PathVariable("id")int id) {
		osi.deleteById(id);
		 return "Insurance deleted successfully with id: " + id;
	}
	
	@PutMapping("/updatebyid/{id}")
	public OrderRequest update(@PathVariable("id")int id,@RequestBody OrderRequest or ) {
	OrderRequest oR=osi.updateOrder(id,or);
	return oR;
	
	
	}
	

}
