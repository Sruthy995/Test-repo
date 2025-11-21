package interfacepack;

public interface Interface1 {
	

public static final int a=5;

int b=6;
	
	public  abstract void display();
public default void show()
{
	//a=6; final variables cannot be assigned
//b=7;
	System.out.println("Hi");
}
public static void sum(int a,int b)
{ 
	int c=a+b;
	System.out.println("sum="+c);
	}
}
