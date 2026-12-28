package com.weshopify.platform.feature.home;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.context.annotation.RequestScope;

@Controller
public class HomeController {
	
	@RequestMapping(value= {"","/","home"})
	public String renderHomePage() {
		System.out.println("i am in home controller");
		return "home.html";
	}
	
}
