package com.sohit.SinglyLinkedList;

public class SinglyLinkedListDemo1 
{
	private static class Node
	{
		int item;
		Node next;
		
		public Node(int item)
		{
			this.item = item;
			this.next = null;
		}
	}
		
	public static void main(String[] args) 
	{
		Node n1 = new Node(100);
		Node n2 = new Node(200);
		Node n3 = new Node(300);
		
		/*Not a behavior of LinkedList
		System.out.println(n1.item);
		System.out.println(n2.item);
		System.out.println(n3.item);
		*/
		
		n1.next = n2;
		n2.next = n3;
		
		System.out.println(n1.item);
		System.out.println(n1.next.item);
		System.out.println(n1.next.next.item);
	}
}
