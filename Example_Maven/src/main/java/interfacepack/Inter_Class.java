package interfacepack;

public class Inter_Class implements Interface1 

{


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Inter_Class obj=new Inter_Class();
		obj.display();
		Interface1 obj1=new Inter_Class();
		obj1.display();
		obj1.show();
		Interface1.sum(5, 7);
		System.out.println(obj1.a);
	}

	@Override
	public void display()
	{
		// TODO Auto-generated method stub
		System.out.println("Hello");
	}

}
