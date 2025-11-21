package interfacepack;

public class Child_Inter implements Inter1,inter2 
{

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		Child_Inter obj=new Child_Inter();
		obj.display();
		obj.sum(6,7);
	}

	@Override
	public void sum(int a, int b)
	{
		// TODO Auto-generated method stub
		int c=a+b;
		System.out.println("Sum="+c);
	}

	@Override
	public void display() 
	{
		// TODO Auto-generated method stub
		System.out.println("HELLO");
	}

}
