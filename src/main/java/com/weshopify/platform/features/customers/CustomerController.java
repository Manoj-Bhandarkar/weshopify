package com.weshopify.platform.features.customers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CustomerController {
	@GetMapping("/customer")
	public String showRegistrationForm() {
		return "sign-up"; 
	}

	@RequestMapping(value={"/customer"}, method = RequestMethod.POST)
	public String viewCustomerDetails(@RequestParam String userName, @RequestParam String email,
			@RequestParam String mobileNumber, @RequestParam String password) {
		System.out.println("name: "+userName);
		System.out.println("email: "+email);
		System.out.println("mobile: "+mobileNumber);
		System.out.println("password: "+password);
		
		return "sign-up.html";
	}
}
