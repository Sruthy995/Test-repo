package assignment;

public class Divisible extends Addition 
{
	public void divisible()
	{
System.out.println("sum="+super.sum(5,5));
	if (c%10==0)
	{
		System.out.println("Divisible");
	}
	else
	{
		System.out.println("Not divisible");
	}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Divisible obj=new  Divisible ();
		 obj.divisible();
	}

}
