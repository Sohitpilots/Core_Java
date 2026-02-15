package com.sohit.ArrayList;

import java.util.ArrayList;
import java.util.List;

class ArrayToList
{
	public static List<String> convetToList(String[] inputArray)
	{
		if(inputArray == null)
		{
			return null;
		}
		
		List<String> list = new ArrayList<>();
		if(inputArray.length == 0)
		{
			return list;
		}
		
		for(String element : inputArray)
		{
			list.add(element);
		}
		return list;
	}
}

public class TesterArray 
{
	public static void main(String[] args) 
	{
		String[] arr1 = {"Java", "Python", "React.js"};
		List<String> list1 = ArrayToList.convetToList(arr1);
		System.out.println("Converted List: "+list1);
		
		String[] arr2 = {};
		List<String> list2 = ArrayToList.convetToList(arr2);
		System.out.println("Empty Array Result: "+list2);
		
		String[] arr3 = null;
		List<String> list3 = ArrayToList.convetToList(arr3);
		System.out.println("Null Array Result: "+list3);
	}

}
