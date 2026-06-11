package com.example.demo.RestApi;

import org.springframework.stereotype.Component;

@Component
public class Student {
	
	

	public Student() {
		
		
		System.out.println("Student bean create"+this.hashCode());
		
	}
	
	
}
