package assignment;

public class This_Fact

{
		int factorial = 1;
		
		public void fact(int n)
		{
			for(int i=1;i<=n;i++)
			{
				factorial=factorial*i;
				
			}

		}
			public void display()
			{
				this.fact(5);
				System.out.println("Factorial = "+factorial);
			}	
		
		public static void main(String[] args) 
	{
			This_Fact obj=new This_Fact();
			obj.display();
	}
}
