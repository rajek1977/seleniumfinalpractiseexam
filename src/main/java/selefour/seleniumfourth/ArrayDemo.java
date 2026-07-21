package selefour.seleniumfourth;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.*;
import java.util.Iterator;
import java.util.Map.Entry;

//import org.apache.commons.math3.util.MultidimensionalCounter.Iterator;

public class ArrayDemo{
	
	public static void main(String[] args) {
		
		ArrayList<String> al= new ArrayList<String>();
		
		al.add("India");
		al.add("UK");
		al.add("US");
		al.add("AUS");
		al.add("FRA");
		System.out.println(al.toString());
		
		al.add(4, "New Zealand");
		System.out.println(al.toString());
		al.remove(3);
		System.out.println(al.toString());
		
		for(String a1:al)
		{
			System.out.println(a1+ " is a great country");
		}
		
		Iterator<String> it=al.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		al.set(3, "Japan");
		System.out.println(al.toString());
		
		HashMap<String,String> hm=new HashMap<String,String>();
		hm.put("India", "New Delhi");
		hm.put("UK", "London");
		hm.put("US", "New York");
		hm.put("Aus", "Sydney");
		hm.put("Japan", "Tokyo");
		
		Set<Map.Entry<String,String>> ms=hm.entrySet();
		
		for(Entry<String, String> ms1:ms)
	{
	System.out.println(ms1.getKey());
	System.out.println(ms1.getValue());
	if(ms1.getKey().equals("Japan"))
	{
		ms1.setValue("Kyoto");
	}
	}
		
		for(Entry<String, String> ms2:ms)
		{
		System.out.println(ms2.getKey() + " " + ms2.getValue());
		//System.out.println(ms1.getValue());
		}
		
		
		
		
	}
	
	
}