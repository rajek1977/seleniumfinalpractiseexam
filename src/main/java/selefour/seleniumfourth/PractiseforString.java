package selefour.seleniumfourth;

//import org.testcontainers.shaded.org.bouncycastle.util.Arrays;

public class PractiseforString {

	
    public static void main(String[] args)
    {
    	StringBuilder ss=new StringBuilder("India is great");
    	System.out.println(ss.reverse());
    	
    	String s1="India is great";
    	
    	char[] ch1=s1.toCharArray();
    	
    	for(int i=ch1.length-1;i>=0;i--)
    	{
    		System.out.print(ch1[i]);
    	}
    }

}
