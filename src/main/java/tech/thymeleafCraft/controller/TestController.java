package tech.thymeleafCraft.controller;

import java.lang.reflect.Array;
import java.util.Arrays;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/test")
public class TestController {
	
	@GetMapping("/home")
	public String homeView() {
		return "index";
	}
	
	@GetMapping("/page1")
	public String page1View(Model model) {
		model.addAttribute("msg", "This is page1.html");
		model.addAttribute("list", Arrays.asList("Man","Divy","Harsh"));
		return "page1";
	}
}
