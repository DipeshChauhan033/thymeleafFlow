package tech.thymeleafCraft.controller;

import java.util.Arrays;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import lombok.val;
import tech.thymeleafCraft.dto.UserDTO;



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
	
	@GetMapping("/form")
	public String openForm(Model model) {
		model.addAttribute("user",new UserDTO());
		return "form";
	}
	
	@PostMapping("/form")
	public String formData(@ModelAttribute("user") @Valid UserDTO data, BindingResult bindingResult, RedirectAttributes redirectAttributes ) {
		
		if(bindingResult.hasErrors()) {
	        return "form";
		}
		
		System.out.println(data);
		redirectAttributes.addFlashAttribute("submitMsg","Data send successfully");
		return "redirect:form";
	}
	
}
