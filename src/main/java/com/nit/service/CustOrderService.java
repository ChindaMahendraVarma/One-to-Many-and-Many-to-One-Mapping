package com.nit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.Customer;
import com.nit.entity.Order;
import com.nit.repository.CustomerRepository;
import com.nit.repository.OrderRepository;

@Service
public class CustOrderService {

	@Autowired
	CustomerRepository custRepo;

	@Autowired
	OrderRepository orderRepo;

	public Customer insertCustomerData(Customer cust) {

		cust.getOrders().forEach(order -> {
			order.setCustomer(cust);
		});
		return custRepo.save(cust);
	}

	public List<Order> addOrdersToCustomers(Long custId, List<Order> orders) {

		Customer customer = custRepo.findById(custId).orElseThrow(() -> new RuntimeException("Custmer ID not Found"));

		orders.forEach(order -> order.setCustomer(customer));

		return orderRepo.saveAll(orders);

	}

	public List<Customer> getAllCustomers() {
		return custRepo.findAll();
	}

	public List<Order> getOrdersByCustomer(Long customerId) {
		return custRepo.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"))
				.getOrders();
	}

}
