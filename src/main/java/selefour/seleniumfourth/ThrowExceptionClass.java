package selefour.seleniumfourth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

public class ThrowExceptionClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n=10;
		
		check(n);
		
	     n=17;
         check(n);
		
         
         ArrayList<String> al=new ArrayList<String>();
         
         al.add("Mumbai");
         al.add("Pune");
         al.add("New Delhi");
         al.add("Hyderabad");
         al.add("Chennai");
         al.add("Bangalore");
         
         System.out.println(al.get(3));
         al.set(3, "Noida");
         System.out.println(al);
         System.out.println("Index of Delhi " + al.indexOf("New Delhi"));
         
         Collections.reverse(al);
         
         System.out.println(al);
         
         LinkedList<String> l1= new LinkedList<String>();
         l1.addLast("Sam");
         l1.addLast("Rajesh");
         l1.addLast("John");
         
         System.out.println(l1);
         l1.addFirst("Ram");
         
         System.out.println(l1);
         
         System.out.println(l1.indexOf("Rajesh"));
         
         l1.add(2, "Shyam");
         
         System.out.println(l1);
         
         l1.reversed();
         
         
	}

	private static void check(int n) {
		// TODO Auto-generated method stub
		try {
			checkEven(n);
			System.out.println("Number is even");
		}catch(Exception e){
			System.out.println(e.getMessage());
		}
//		if(n%2==0)
//			System.out.println("Number is even");
//		else
//			throw new IllegalArgumentException("Number is odd " + n);
		
		
	}

	private static void checkEven(int n) {
		// TODO Auto-generated method stub
		if(n%2!=0)
			throw new IllegalArgumentException("Number is odd " + n);
	}

}
