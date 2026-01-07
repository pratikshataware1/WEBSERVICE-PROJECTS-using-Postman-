package edu.cjc.app.servicei;

import java.util.List;
import java.util.Map;

import edu.cjc.app.model.OrderRequest;

public interface OrderServicei {

	public OrderRequest saveOrder(OrderRequest or);

	public List<OrderRequest> getAllOrder();

	public void deleteById(int id);

	public OrderRequest updateOrder(int id, OrderRequest or);

	
}
