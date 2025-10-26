package springBoot.spring_exception.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import springBoot.spring_exception.model.Student;
import springBoot.spring_exception.service.StudentService;

@RestController
//works same as @Controller and @ResponseBody
public class Studentcontroller {
	@Autowired
	StudentService studentService;
	@GetMapping("/a")
	public Student getStdbyid(@RequestParam int id) {
		return studentService.getStdbyid(id);
	}
}
