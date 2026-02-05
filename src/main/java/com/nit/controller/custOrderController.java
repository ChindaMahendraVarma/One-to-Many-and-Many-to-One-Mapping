package com.nit.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.entity.Customer;
import com.nit.entity.Order;
import com.nit.response.ResponseMessage;
import com.nit.service.CustOrderService;

@RestController
@RequestMapping("/cust/order")
public class custOrderController {
	@Autowired
	CustOrderService service;
	@PostMapping("/add")
	public ResponseEntity<ResponseMessage> custOrder(@RequestBody Customer cust) {

		Customer insertData = service.insertCustomerData(cust);
		
		return ResponseEntity
				.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, "SUCCESS", "order is successfully placed",insertData));

	}
	
	
	 @PostMapping("/customer/{customerId}/orders")
	    public ResponseEntity<ResponseMessage> addOrders(@PathVariable Long customerId, @RequestBody List<Order> orders) {
		 List<Order> ordersToCustomers = service.addOrdersToCustomers(customerId, orders);

		 return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, "SUCCESS", "order is successfully placed",ordersToCustomers));
	    }
	 
	 
	 @GetMapping("/customers")
	    public ResponseEntity<List<Customer>> getCustomers() {
	        return ResponseEntity.ok(service.getAllCustomers());
	    }
	 
	   @GetMapping("/customer/{id}/orders")
	    public ResponseEntity<List<Order>> getOrders(@PathVariable Long id) {
	        return ResponseEntity.ok(service.getOrdersByCustomer(id));
	    }
}