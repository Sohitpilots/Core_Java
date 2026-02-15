package com.sohit.collections;

import java.util.Scanner;
import java.util.Vector;

record Book(Integer id, String title, String author)
{
	
}

class Library
{
	public void displayAvailableBooks(Vector<Book> books)
	{
		if(books.isEmpty())
		{
			System.out.println("No books available in the library.");
			return;
		}
		
		System.out.println("Available Books in the Library :");
		for(Book book : books)
		{
			System.out.println(" "+book);
		}
	}
	
	public void issueBook(Vector<Book> books, Scanner sc)
	{
		System.out.println("Enter Book id which for Book issue :");
		int id = Integer.parseInt(sc.nextLine());
		
		boolean found = false;
		
		for(Book book : books)
		{
			if(book.id().equals(id))
			{
				System.out.println(" Issued: "+book);
				books.remove(book);
				found = true; 
				break;
			}
		}
		
		if(!found)
		{
			System.out.println("Book with ID "+id+" not found.");
		}
	}
	
	public void searchBook(Vector<Book> books, Scanner sc)
	{
		System.out.println("Enter keyword to search by title or author: ");
		String keyword = sc.nextLine();
		
		boolean found = false;
		
		for(Book book : books)
		{
			if(book.title().equalsIgnoreCase(keyword) || book.author().equalsIgnoreCase(keyword))
			{
				System.out.println("Found: "+book);
				found = true;
			}
		}
		
		if(!found)
		{
			System.out.println("No matching books found.");
		}	
	}
	
}

public class LibraryManagement 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		Library library = new Library();
		
		Vector<Book> books = new Vector<>();
		
		books.add(new Book(101, "Core Java", "Mr James"));
		books.add(new Book(102, "Adv Java", "Mr Robert"));
		books.add(new Book(103, "Head First Java", "Miss Kathy Sierra"));
		books.add(new Book(104, "Programming in C", "Mr Denis"));
		
		while(true)
		{
			System.out.println("Select from the Menu :");
			System.out.println("\t 1) Display Books Available in the Library :");
			System.out.println("\t 2) Search a Book in the Library :");
			System.out.println("\t 3) Issue a Book from the Library :");
			System.out.println("\t 4) Exit from the application :");
			
			System.out.print("Please Enter your Choice :");
			int choice = Integer.parseInt(sc.nextLine());
			
			switch(choice)
			{
			   case 1->
			   {
				   library.displayAvailableBooks(books);
			   }
			   
			   case 2->
			   {
				   library.searchBook(books, sc);
			   }
			   
			   case 3->
			   {
				   library.issueBook(books, sc);
			   }
			   
			   case 4->
			   {
				   System.out.println("Thank you for Visiting..");
				   sc.close();
				   System.exit(0);
			   }
			   
			   default ->
			       System.out.println("Invalid Choice. Please try again.");
			}
		}
	}

}
