package com.sohit.ArrayList;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

class Student implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private Integer studentId;
	private String studentName;
	private double studentFees;
	private LocalDate dateOfAdmission;
	
	public Student(Integer studentId, String studentName, double studentFees, LocalDate dateOfAdmission)
	{
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentFees = studentFees;
		this.dateOfAdmission = dateOfAdmission;
	}
	
	public static Student getStudentObject()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Student Id:");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Student Name:");
		String name = sc.nextLine();
		
		System.out.print("Enter Student Fees:");
		double fees = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter Date of Adimission:");
		LocalDate doa = LocalDate.parse(sc.next());
		sc.close();
		
		return new Student(id, name, fees, doa);	
	}
	 
	@Override
	public String toString() 
	{
		return "Student [studentId="+studentId+", studentName="+studentName+", studentFees="+studentFees+", dateOfAdmission="+dateOfAdmission+"]";
	}
}

public class StoreObject 
{
	public static void main(String[] args) 
	{
		ArrayList<Student> studentList = new ArrayList<>();
		
		Scanner sc = new Scanner(System.in);
		String choice;
		
		do {
			Student student = Student.getStudentObject();
			studentList.add(student);
			
			System.out.println("Do you want to add another student? (yes/no):");
			choice = sc.next();
		}
		while (choice.equalsIgnoreCase("yes"));
		
		//Serialization
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Student.txt"))) 
		{
			oos.writeObject(studentList);
			System.out.println("Student objects stored successfully.");
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			
		}
		sc.close();
	}
	
	public class RetrieveObject
	{
		public static void main(String[] args)
		{
			//De-serialization
			try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("Student.txt")))
			{
				@SuppressWarnings("unchecked")
				ArrayList<Student> studentList = (ArrayList<Student>) ois.readObject();
				
				System.out.println("Student Details Retrieved:");
				for(Student s : studentList)
				{
					System.out.println(s);
				}
			}
			catch(Exception e)
			{
				e.printStackTrace();
				
			}
		}
	}
}


