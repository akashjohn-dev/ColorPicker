package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ColorController {
	
	@GetMapping("/")
    public String show_color_picker(@RequestParam(defaultValue = "#123456") String color, Model model) { 
	
		model.addAttribute("selectedColour", color);
		return "home";
    }

}