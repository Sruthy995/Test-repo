package abstractclass;

public abstract class Abstract_Parent {
	public abstract void display();
	public abstract int sum(int a,int b);
	
	public void difference(int a,int b)
	{
		int c =a-b;
		System.out.println("Difference="+c);
	}
	public Abstract_Parent(int c,int d)
	{
		int sum=c+d;
		System.out.println("sum="+sum);
		
	}
	public Abstract_Parent()
	{
		System.out.println("this is a default constructor");
	}
}

