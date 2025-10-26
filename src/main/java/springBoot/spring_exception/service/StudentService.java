package springBoot.spring_exception.service;

import java.util.HashMap;

import org.springframework.stereotype.Service;

import springBoot.spring_exception.exceptionhamdling.InvalidException;
import springBoot.spring_exception.model.Student;

@Service
public class StudentService {


	HashMap<Integer, Student> studentdb=new HashMap<Integer, Student>();
	public StudentService() {
		studentdb.put(1, new Student(11,"Praveen"));
		studentdb.put(2, new Student(12,"Nagesh"));
	}
	
	public Student getStdbyid(int id) {
		if(id<=0) {
			throw new InvalidException("Invalid id");
		}else 
		{
			return studentdb.get(id);
		}
	}
}
