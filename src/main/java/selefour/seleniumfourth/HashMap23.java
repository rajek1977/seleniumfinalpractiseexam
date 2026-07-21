package selefour.seleniumfourth;


import java.util.*;  
public class HashMap23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<Integer,String> hm= new HashMap<Integer,String>();
		
		hm.put(1,"Ram");
		hm.put(2,"Rajesh");
		hm.put(3,"Shyam");
		hm.put(4,"Radha");
		hm.put(5,"Sita");
		
		System.out.println(hm.size() + " is the collection size");
		
		HashMap<Integer,String> hn= new HashMap<Integer,String>();
		
		hn.putAll(hm);
		
		System.out.println(hn);
		if(!hn.isEmpty())
		{
			System.out.println(hn.size() + " is the hn collection size");
		}
		
		if(hn.containsKey(2))
		{
			System.out.println(hn.get(2));
		}
		
	}

}
