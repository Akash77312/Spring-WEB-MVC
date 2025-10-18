package in.akash.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.akash.binding.Student;
import in.akash.entity.StudentEntity;
import in.akash.repository.StudentRepository;

@Controller
public class StudentController {
	
	@Autowired
	private StudentRepository repo;
	
	@GetMapping("/")
	public String LoadForm(Model model) {
		
		loadForm(model);
		
		return "index";
	}

	private void loadForm(Model model) {
		List<String> coursesList = new ArrayList<>();
		coursesList.add("Java");
		coursesList.add("Python");
		coursesList.add("DevOps");
		coursesList.add("AWS");
		
		List<String> timingsList = new ArrayList<>();
		timingsList.add("Morning");
		timingsList.add("AfeterNoon");
		timingsList.add("Evening");
		
		Student student = new Student();
		
		model.addAttribute("courses",coursesList);
		model.addAttribute("timings",timingsList);
		model.addAttribute("student",student);
	}
	
	@PostMapping("/save")
	public String handleSubmit(Student s,Model model) {
		System.out.println(s);
		

//		logic to save
		StudentEntity entity = new StudentEntity();
		BeanUtils.copyProperties(s, entity);
		
		entity.setTiming(Arrays.toString(s.getTimings()));
		
		repo.save(entity);
		model.addAttribute("msg","Student Save.");
		
		 
		loadForm(model);
		
		return "index";
	}
	
	@GetMapping("/viewStudents")
	public String getStudentsData(Model model) {
		
		List<StudentEntity> studentsData = repo.findAll();
		
		model.addAttribute("students",studentsData);
		
		return "data";
	}
	
	
	
	
	
}
