package com.weshopify.platform.features.customers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.weshopify.platform.features.customers.service.CustomerService;


@Controller
public class CustomerController {
	
	Logger log = LoggerFactory.getLogger(CustomerController.class);
	
	@Autowired
	private CustomerService customerService;
	
	@RequestMapping(value={"/customer"}, method=RequestMethod.GET)
	public String showRegistrationForm() {
		log.info("in render sign up page");
		return "sign-up"; 
	}

	@RequestMapping(value={"/customer"}, method = RequestMethod.POST)
	public String viewCustomerDetails(CustomerBean customer, Model model) {
		log.info("Customer Registration info ");
		log.info("+customer.toString()");
		customer = customerService.saveCustomer(customer);
		if(customer.getCustomerId() > 0) {
			String message = "User Registration Successful! Please click here <a href='/'>Login</a> to Login.";
			model.addAttribute("message", message);
		}
		return "sign-up.html";
	}
	@RequestMapping(value="/login",method=RequestMethod.POST)
	public String loginCustomer(CustomerBean customer, Model model) {
		String userName = customer.getUserName();
		String password = customer.getPassword();
		boolean isLogin = StringUtils.hasText(userName) && StringUtils.hasText(password);
		if(isLogin) {
			return "dashboard.html";
		}
		model.addAttribute("message",isLogin);
		return "home.html";
	}
}
