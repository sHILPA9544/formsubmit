package com.ty;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
public class UserController {
	@Autowired
	
	private UserDao dao;
	@GetMapping("/form")
	public String showform(Model model) {
		model.addAttribute("user",new User());
		return "form";
	}
	
	@PostMapping("/submit")
	public String submitform(@ModelAttribute User user) {
		dao.save(user);
		return "redirect:/success";
	}
@GetMapping("/success")
public String showsuccesspage() {
    return "success";
}

}
