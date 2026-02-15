package com.sohit.ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class Book
{
	private String title;
	private String author;
	private long isbn;
	private double price;
	private int quantity;
	
	public Book(String title, String author, long isbn, double price, int quantity)
	{
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.price = price;
		this.quantity = quantity;
	}
	
	public String getTitle()
	{
		return title;
	}
	public String getAuthor()
	{
		return author;
	}
	public long getIsbn()
	{
		return isbn;
	}
	public double getPrice()
	{
		return price;
	}
	
	public void setQuantity(int quantity)
	{
		this.quantity = quantity;
	}
	public int getQuantity()
	{
		return quantity;
	}
	
	public String displayBook()
	{
		return "(title="+title+",author="+author+", isbn="+isbn+", price="+price+", quantity="+quantity+")";
	}
}

class Library
{
	private ArrayList<Book> books;
	
	//no-argument constructor
	public Library()
	{
		books = new ArrayList<>();
	}
	
	public void addBook(Book book)
	{
		if(isIsbnExists(book.getIsbn()))
		{
			System.out.println("Book with the same ISBN "+book.getIsbn()+" already exists.");
			return;
		}
		books.add(book);
		System.out.println("Book added successfully.");
	}
	
	private boolean isIsbnExists(long isbn)
	{
		return searchBookByISBN(isbn) != null;
	}
	
	private Book searchBookByISBN(long isbn)
	{
		for(Book book : books)
		{
			if(book.getIsbn() == isbn)
			{
				return book;
			}
		}
		return null;
	}
	
	public void displayAllBooks()
	{
		if(books.isEmpty())
		{
			System.out.println("No books available in the library.");
			return;
		}
		for(Book book : books)
		{
			System.out.println(book.displayBook());
		}
	}

	public void updateBookQuantityByISBN(long isbn, int newQuantity)
	{
		Book book = searchBookByISBN(isbn);
		
		if(book == null)
		{
			System.out.println("Book with ISBN "+isbn+" not found.");
			return;
		}
		if(newQuantity<=0)
		{
			System.out.println("Invalid quantity.");
			return;
		}
		
		book.setQuantity(newQuantity);
		System.out.println("Quantity updated successfully. new quantity= "+newQuantity);
	}
	
	public void deleteBookByTitle(String title)
	{
		if(title==null || title.isEmpty())
		{
			System.out.println("Book Title cannot be blank");
		}
		
		Iterator<Book> itr = books.iterator();
		while(itr.hasNext())
		{
			Book book = itr.next();
			if(book.getTitle().equalsIgnoreCase(title))
			{
				itr.remove();
				System.out.println(title+ "book has removed successful...");
			}
		}
		System.out.println("Book with title "+title+" not found.");
	}
}

public class BookLibraryManagement 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		Library library = new Library();
		
		while(true)
		{
			System.out.println("1. Add Book");
			System.out.println("2. Display Books");
			System.out.println("3. Update Quantity");
			System.out.println("4. Delete Book");
			System.out.println("5. Exit");
			
			System.out.print("Choose an option: ");
			int choice = Integer.parseInt(sc.nextLine());
			
			switch(choice)
			{
			   case 1:
				   System.out.print("Enter Title:");
				   String title = sc.nextLine();
				   
				   System.out.print("Enter Author:");
				   String author = sc.nextLine();
				   
				   System.out.print("Enter ISBN:");
				   long isbn = Long.parseLong(sc.nextLine());
				   
				   System.out.print("Enter Price:");
				   double price = Double.parseDouble(sc.nextLine());
				   
				   System.out.print("Enter Quantity:");
				   int quantity = Integer.parseInt(sc.nextLine());
				   
				   Book book = new Book(title, author, isbn, price, quantity);
				   library.addBook(book);
				   break;
				   
			   case 2:
				   library.displayAllBooks();
				   break;
				   
			   case 3:
				   System.out.print("Enter ISBN:");
				   long ISBN = Long.parseLong(sc.nextLine());
				   
				   System.out.println("Updating quantity of book :");
				   
				   System.out.print("Enter new Quantity:");
				   int newQuantity = Integer.parseInt(sc.nextLine());
				   library.updateBookQuantityByISBN(ISBN, newQuantity);
				   break;
				   
			   case 4:
				   System.out.print("Enter Book Title :");
				   String bookTitle = sc.nextLine();
				   library.deleteBookByTitle(bookTitle);
				   break;
				   
			   case 5:
				   System.out.println("Exiting from the Application. Thank you!!!");
				   sc.close();
				   System.exit(0);
				   
			   default :
				   System.out.println("Invalid choice.");
			}
		}
	}
}
