package abstractclass;

public class Abstract_Child extends Abstract_Parent
{
	public Abstract_Child(int c, int d) {
		super(c, d);
		// TODO Auto-generated constructor stub
	}
public Abstract_Child()
{
	
}

	public static void main(String[] args) {
		Abstract_Child obj=new Abstract_Child();
		Abstract_Parent obj1=new Abstract_Child(4,5);
	
		//abstract class reference creation
		obj.display();
		obj.difference(6, 3);
		 //TODO Auto-generated method stub
System.out.println("sum="+obj.sum(4, 4));
obj.show();
obj1.display();
obj1.difference(4, 2);
System.out.println("sum="+obj1.sum(2, 3));
	}

	
	@Override
	public int sum(int a, int b) {
		int c=a+b;
		// TODO Auto-generated method stub
		return c;
	}


	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("This is a Abstract method");
	}

public void show()
{
	System.out.println("Hello");
	

	
}
}