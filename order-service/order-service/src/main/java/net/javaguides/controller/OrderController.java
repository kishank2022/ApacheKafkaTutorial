package net.javaguides.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.javaguides.dto.Order;
import net.javaguides.dto.OrderEvent;
import net.javaguides.kafka.OrderProducer;

@RestController
@RequestMapping("/api/v1")
public class OrderController {

	private OrderProducer orderProducer;

	public OrderController(OrderProducer orderProducer) {
		// super();
		this.orderProducer = orderProducer;
	}
	
	@PostMapping("/orders")
	public String placeOrder(@RequestBody Order order) {
		
		System.out.println("Order Request Dto-"+order.toString());		
		order.setOrderId(UUID.randomUUID().toString());		
		OrderEvent orderEvent = new OrderEvent();
		orderEvent.setStatus("PENDING");
		orderEvent.setMessage("Order status is pending");
		orderEvent.setOrder(order);		
		orderProducer.sendMessage(orderEvent);
		return "Order placed successfully!!";
	}
	
	
	
}
