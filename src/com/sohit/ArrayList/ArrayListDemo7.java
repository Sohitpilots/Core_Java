package com.sohit.ArrayList;

import java.util.ArrayList;
import java.util.List;

record Professor(String name, String specialization)
{
	
}

class Department
{
	private String deptName;
	private List<Professor> listOfProfessors;
	
	public Department(String deptName)
	{
		this.deptName = deptName;
		listOfProfessors = new ArrayList<>();
	}
	
	public String getDeptName()
	{
		return this.deptName;
	}
	
	public void addProfessor(Professor professor)
	{
		listOfProfessors.add(professor);
	}
	
	public List<Professor> getListOfProfessors()
	{
		return this.listOfProfessors;
	}

}
public class ArrayListDemo7 
{
	public static void main(String[] args) 
	{
		Department cs = new Department("Computer Science");
		cs.addProfessor(new Professor("James", "Java"));
		cs.addProfessor(new Professor("Tim", "HTML"));
		cs.addProfessor(new Professor("Denis", "C"));
		
		System.out.println("Professors in "+cs.getDeptName()+" Department");
		List<Professor> listOfProfessors = cs.getListOfProfessors();
		
		for(Professor professor : listOfProfessors)
		{
			System.out.println(professor);
		}
		
		 

	}

}
