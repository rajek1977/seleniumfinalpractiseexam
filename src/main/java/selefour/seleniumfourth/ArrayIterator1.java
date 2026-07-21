package selefour.seleniumfourth;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import ch.qos.logback.core.recovery.ResilientSyslogOutputStream;

public class ArrayIterator1{

	public static void main(String[] args)
	{
		List<String> al= new ArrayList<String>();
		
		al.add("New Delhi");
		al.add("Mumbai");
		
		al.add("Pune");
		al.add("Chennai");
		al.add("Bangalore");
		
		Iterator<String> it=al.iterator();
		while(it.hasNext())
		{
			String stm=it.next();
			System.out.println("City is " + stm);
			if(stm.equals("Chennai"))
			{
				System.out.println(al.get(3));
//				al.get(3);
				al.set(3, "Noida");
			}
		}
		System.err.println(al);
		
//
		
		Scanner sc= new Scanner(System.in);
		while(sc.hasNext())
		{
			int b1=sc.nextInt();
			int b2=sc.nextInt();
			
			System.out.println(b1+b2);
			break;
			
		}
		sc.close();
		
		String word = "radar";
		char[] ch1=word.toCharArray();
		
		ArrayList<Character> al3= new ArrayList<Character>();
		for(int i=0;i<ch1.length;i++)
		{
			al3.add(ch1[i]);
		}
		Collections.reverse(al3);
		System.out.println(al3);
       // System.out.println("Is '" + word + "' a palindrome? " + isPalindrome(word));
		
		char[] ch2= {'c','r','k','m','t'};
		for(int i=0;i<ch2.length;i++)
		{
			System.out.println(ch2[i]);
		}
		for(int i=ch2.length;i>0;i--)
		{
			System.out.println(ch2[i-1]);
		}
		
		ArrayList<Character> al4=new ArrayList<Character>();
		al4.add('B');
		al4.add('M');
		al4.add('K');
		al4.add('M');
		al4.add('B');
		al4.add('R');
		
		for(Character k:al4)
		{
			int count=0;
			for(int i=0;i<al4.size();i++)
			{
				
				if(k.equals(al4.get(i)))
				{
					count=count+1;
				
				}
			}
			System.out.println("Character " + k + " is repeated " + count +" times");
			
		}
	}

	private static boolean isPalindrome(String word) {
		// TODO Auto-generated method stub
		if (word == null) return false;
		String rev= new StringBuilder(word).reverse().toString();
		return word.equals(rev);
	}
}
