package com.cjc.model.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class FarmerController {
	@RequestMapping(value="/farmer")
	public String HandleFamerRequest()
	{
		System.out.println("Inside Landing Page");
		return "index";
	}
	
	
	

}
