package edu.cjc.app.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import edu.cjc.app.model.OrderRequest;
import edu.cjc.app.model.OrederIditem;
import edu.cjc.app.repository.OrderRepo;
import edu.cjc.app.servicei.OrderServicei;

@Service
public class OrderServiceImpl  implements OrderServicei{

   
	@Autowired
	OrderRepo orepo;

	@Override
	public OrderRequest saveOrder(OrderRequest or) {
		double totalAmount = 0;

		for (OrederIditem item : or.getOrderItems()) {
		    double itemTotal = item.getProduct().getUnitprice() * item.getQuantity();
		    item.setTotalprice(itemTotal);   
		    totalAmount += itemTotal;	
		    or.getPayment().setAmount(totalAmount);
		}
        return orepo.save(or);
		
	
	}


	@Override
	public List<OrderRequest> getAllOrder() {
	
		
		return orepo.findAll();
	}


	@Override
	public void deleteById(int id) {
		orepo.deleteById(id);
		
	}


	@Override
	public OrderRequest updateOrder(int id, OrderRequest or) {
		OrderRequest ort= orepo.findById(id).orElseThrow();
		ort.setCustomer(or.getCustomer());
		ort.setOrderItems(or.getOrderItems());
		ort.setPayment(or.getPayment());
		ort.setShipment(or.getShipment());
		ort.setCurrentStatus(or.getCurrentStatus());
		return orepo.save(ort);
	}



}
