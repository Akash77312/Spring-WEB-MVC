package in.akash.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.ui.Model;



@Controller
public class MyController {
//  1 Method
	@GetMapping("/mywelcome")
    public ModelAndView getwelcomemsg(@RequestParam String name) {
        ModelAndView mav = new ModelAndView();
        String msgTxt = name + " Welcome to the World";
        mav.addObject("msg", msgTxt);
        mav.setViewName("index");
        return mav;
    }
	
//  2 Method
	@GetMapping("/mygreet")
    public String getgreetmsg(@RequestParam String name, Model model) {
        model.addAttribute("msg", name + " Good evening...");
        return "index";
    }
}




