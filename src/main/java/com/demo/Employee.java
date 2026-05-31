package com.demo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Employee {

	private int empid;
	private String empname;
	private int empsal;
	private String empadd;
	
	public void display()
	{
		System.out.println(empid+" "+empname+" "+empsal+" "+empadd);
	}
	
}
