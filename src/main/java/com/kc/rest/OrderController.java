package com.kc.rest;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kc.entity.Order;
import com.kc.repo.OrderRepository;

@RestController
@RequestMapping("/orders")
public class OrderController {

	private OrderRepository orderRepository;

	public OrderController(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}

	@PostMapping
	public Order addOrder(@RequestBody Order order) {
		return orderRepository.save(order);
	}

	@GetMapping
	public List<Order> getOrders() {
		return orderRepository.findAll();
	}

	@GetMapping("{id}")
	public Order getOrderById(@PathVariable int id) {
		return orderRepository.getReferenceById(id);
	}

}
