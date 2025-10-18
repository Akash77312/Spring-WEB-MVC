package in.akash.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class requestParam {

	//	http://localhost:8080/msg?name=akash
	@GetMapping("/msg")
	public ModelAndView getMsg(@RequestParam ("name") String uname) {
//				@RequestParam String name-->when matching query parameter name and this name
		String msgTxt = "Haii "+uname+ " ! Good Morning..";
		
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg",msgTxt);
		mav.setViewName("index");
		return mav;
	}
	
	
	//	http://localhost:8080/book?name=Akash&author=Raj
	@GetMapping("/book")
	public ModelAndView getMsg(@RequestParam String name,String author) {
		
		String msgTxt = "Name : "+name+ " Author Name :"+author;
		
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg",msgTxt);
		mav.setViewName("index");
		return mav;
	}
}
