package com.example.demo.RestApi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestApiController {
	@Autowired
	private Student student1;
	@Autowired

	private Student student2;
	@Autowired

	private Student student3;

	
	
	//separte hash code // prototype
	
	public RestApiController() {
	System.out.println("student controller bean"+this.hashCode());
	}


	@RequestMapping("/student1")
	public Integer getStudentadd() {
		
		
		return student1.hashCode();
	}
	

	@RequestMapping("/student2")
	public Integer getStudentadd2() {
		
		
		return student2.hashCode();
	}
	

	@RequestMapping("/student3")
	public Integer getStudentadd3() {
		
		
		return student3.hashCode();
	}
	
	

}
