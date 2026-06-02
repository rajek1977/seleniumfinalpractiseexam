package selefour.seleniumfourth;

public class SIBIIBProg2 {
	
	static
	{
		System.out.println("SIB");
	}
	{
		System.out.println("IIB 1");
	}
	{
		System.out.println("IIB 2");
	}
	SIBIIBProg2()
	{
		System.out.println("Constrcutor 1");
	}
	SIBIIBProg2(int a)
	{
		System.out.println("Constrcutor 2");
	}
	public static void main(String[] args) 
	{
		System.out.println("Main Method");
		new SIBIIBProg2();
		new SIBIIBProg2(100);
	}

}
