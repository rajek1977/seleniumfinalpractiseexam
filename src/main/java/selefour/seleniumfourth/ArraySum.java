package selefour.seleniumfourth;

import java.util.ArrayList;
import java.util.HashSet;

public class ArraySum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] nums=new int[5];
		
		int[] nums2= {8,9,3,2,5};
		
		int sum=0;
		
		for(int i=0;i<nums2.length;i++) {
			sum=sum+nums2[i];
		}
		
		System.out.println("Sum of array numbers is " + sum);
		
		int[] nums4= {2,5,6,2,6};
		
		HashSet<Integer> al=new HashSet<Integer>();
		
		for(int i=0;i<nums4.length;i++)
		{
			al.add(nums4[i]);
		}
		System.out.println(al);
	}

}
