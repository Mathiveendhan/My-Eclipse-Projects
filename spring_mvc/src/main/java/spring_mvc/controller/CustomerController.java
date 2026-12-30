package spring_mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CustomerController {
 
	@RequestMapping("/in")
	public void insertCustomer() {
		System.out.println("Customer data inserted");
	}
	
	@RequestMapping("/de")
	public void deleteCustomer() {
		System.out.println("Customer data deleted");
	}
}
