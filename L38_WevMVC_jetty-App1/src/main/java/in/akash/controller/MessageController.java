package in.akash.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MessageController {

	
	@GetMapping("/welcome")
	@ResponseBody
	public String getWelcomeMsg() {
		return "Welcome to Akash";
	}
	
	@GetMapping("/greet")
	public String getGreetMsg(Model model) {
		model.addAttribute("msg","Hello Good Evening..");
		return "index";
	}
}
