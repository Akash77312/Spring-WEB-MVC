package in.akash.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import in.akash.binding.User;
import org.springframework.ui.Model;

@Controller
public class UserController {
	
	@GetMapping("/")
	public String loadFrom() {
		return "index";
	}
	
	@PostMapping("/user")
	public String handleSubmitButton(User user, Model model) {
		System.out.println(user);

		// Saved in DataBase		
		
		model.addAttribute("msg","User Saved");
		return "index";
	}
	
}
