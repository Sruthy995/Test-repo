package exceptionpack;

public class Exceptionclass {
	
	public static void main(String[] args) {
		/*int a=8;
		int b=0;
	int c=a/b;

		// TODO Auto-generated method stub
System.out.println(c); -----------------------------------ArithematicException*/
	try
	{
		int ar[]= {3,5,7,3};
	
	 for(int i=0;i<=4;i++)
	 {
	System.out.print(ar[i]); //------------------------------ArrayIndexOutOfBondException 
	 }
	}
	/*catch(ArrayIndexOutOfBoundsException ar)
	{
	System.out.println("\nException handled");
		
	}*/

	finally
	{
	System.out.println("Important code");
	}
	System.out.println("hi");
	 
	/* String a=null;
	 System.out.println(a.length());----------------------NullPointerException */
			
	}
}
