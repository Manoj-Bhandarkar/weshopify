package com.weshopify.platform.features.customers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class CustomerController {
	@GetMapping("/customer")
	public String showRegistrationForm() {
		return "sign-up"; 
	}

	@RequestMapping(value={"/customer"}, method = RequestMethod.POST)
	public String viewCustomerDetails(CustomerBean customer) {
		System.out.println("name: "+customer.getUserName());
		System.out.println("email: "+customer.toString());
		
		return "sign-up.html";
	}
}
