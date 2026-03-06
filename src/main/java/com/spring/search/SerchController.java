package com.spring.search;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.view.RedirectView;

@Controller
 public class SerchController {
	
 

	@RequestMapping("/")
 	public String showSearch()
	{
		return "Search_Form";
	}
	
	@RequestMapping("/search")
 	public RedirectView HandleSearch(@RequestParam("search") String query)
	{
		System.out.print( query );
		String url="https://www.google.com/search?q= "+query ;
		RedirectView redirectView = new RedirectView();
		redirectView.setUrl( url);
		
		return redirectView;
	}
}
