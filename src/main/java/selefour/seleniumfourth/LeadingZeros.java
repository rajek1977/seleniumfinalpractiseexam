package selefour.seleniumfourth;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class LeadingZeros {

	public static double intA;
	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		
	//	long intB= 000123569L;
		
//		intA=0000423;
//		for(int i=0;i<6;i++)
//		{
//       		double intB =intA/10;
//       		double intC =intA%10;
//       		double intD;
//       		
//       		if(intB!=0)
//       		{
//       		    intD=intB/10;
//       			double intE =intB%10;
//       		}
//       		if(intD!=0)
       			
  int[] arrNum= {23,12,20,5,16};
  Arrays.sort(arrNum);
  
  System.out.println(arrNum);
  for(int i=0;i<arrNum.length;i++)
  {
	  System.out.println(arrNum[i]);
	  
  }
  System.out.println("Largest element in array is " +arrNum[arrNum.length-1]);
  
     BufferedReader br= new BufferedReader(new FileReader("C:\\Rajesh\\Trainings\\Automation frameworks\\how to choose between selenium and.txt"));
     String line;
     
     try {
		while((line=br.readLine())!=null)
		 {
			 System.out.println(line);
		 }
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}

}
