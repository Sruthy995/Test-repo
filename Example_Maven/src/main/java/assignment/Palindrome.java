package assignment;

public class Palindrome {
	
	public static int reversenum()
	{
		 int num=121;
		 int reverse = 0;
		
	
	//System.out.print("Reverse number is ");

	while (num!=0)
	{
	reverse=num%10;
	num=num/10;
	return reverse;
	
	}
	return reverse;
	}
	public static void checking()
	{
		int num=121;
		int reverse = 0;
		
		System.out.println("\n"+reversenum());
		if(num==reverse)
		{
			System.out.println("\n Palindrome");
		
		}
		else
			{
			System.out.println("\n Not palindrome");
			}
		
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		reversenum();
		checking();
	}

}
