package in.akash.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class carController {
	
//http://localhost:8080/car/1000/hyd   --->> black
//http://localhost:8080/car/8/hyd		--->> red
	@GetMapping("/car/{carId}/hyd")
	public ModelAndView getCarColor(@PathVariable Integer carId) {
		ModelAndView mav = new ModelAndView();
		
		String color = null;
		if(carId<=100) {
			color="red";
		}else {
			color = "black";
		}
		
		mav.addObject("msg","Car color is :: "+color);
		mav.setViewName("index");
		return mav;
		
	}
	

//	http://localhost:8080/stock/Audi/location/BGL
	@GetMapping("/stock/{brand}/location/{loc}")
	public ModelAndView getCarColor(@PathVariable String brand,@PathVariable String loc) {
		ModelAndView mav = new ModelAndView();
		
		mav.addObject("msg","In "+loc+" "+brand+" car out of Stocks.");
		mav.setViewName("index");
		return mav;
		
	}
	
}
