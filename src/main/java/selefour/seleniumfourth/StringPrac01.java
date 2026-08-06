package selefour.seleniumfourth;

public class StringPrac01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StringBuilder sb = new StringBuilder("India is loved");

		System.out.println(sb.reverse());

		String s = new String("India is great");

		for (int i = s.length() - 1; i >= 0; i--) {
			System.out.print(s.charAt(i));
		}
		System.out.println(" ");

	

	int[] nums= {1,3,3,4,5,6,6,7,8,9,9};
	
	int count=0;

	for(int i = 0;i<nums.length;i++)
	{
       for(int j=0;j<nums.length;j++)
       {
    	   if(nums[i]==nums[j] && i!=j)
    	   {
    		   count=count+1;
    		   if(count>1) {
    		   System.out.println("Integer " + nums[i]+ " is repeated at index " + j);
    		   }
    	   }
       }
	}
}
}