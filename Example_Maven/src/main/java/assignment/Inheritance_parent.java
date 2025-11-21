package assignment;

import java.util.Scanner;

public class Inheritance_parent 
{

	double basicpay;
	double deduction;
	double bonus;
	public void show()
	{
	
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the Basic pay");
		basicpay=sc.nextDouble();
		System.out.println("Enter Deduction");
		deduction=sc.nextDouble();
		System.out.println("Enter the bonus");
		
		
		 bonus=sc.nextDouble();
	}		
		
}
