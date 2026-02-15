package com.sohit.Vector;

import java.util.Iterator;
import java.util.Vector;

record Player(Integer id, String name, Double basePrice)
{
	
}

class IPLAuction
{
	private String iplTeam;
	private Vector<Player> listOfPlayers;
	
	public IPLAuction(String iplTeam)
	{
		this.iplTeam = iplTeam;
		listOfPlayers = new Vector<>(15);   //Composition
	}
	
	public void add(Player player)
	{
		listOfPlayers.add(player);
	}
	
	public void retainOrRelease()
	{
		Iterator<Player> iterator = listOfPlayers.iterator();
		
		while(iterator.hasNext())
		{
			Player player = iterator.next();
			if(player.basePrice()>500)
			{
				iterator.remove();
			}
		}
	}
	
	public void displayAllPlayers()
	{
		for(Player player : listOfPlayers)
		{
			System.out.println(player);
		}
	}	
}

public class VectorDemo7 
{
	public static void main(String[] args) 
	{
		IPLAuction ipl = new IPLAuction("SRH");
		ipl.add(new Player(101, "Abhishek", 5000D));
		ipl.add(new Player(102, "Head", 4500D));
		ipl.add(new Player(103, "Klasen", 6000D));
		ipl.add(new Player(104, "Kishan", 5500D));
		ipl.add(new Player(105, "Bhuvi", 4000D));
		ipl.retainOrRelease();
		ipl.displayAllPlayers();
	}
}
