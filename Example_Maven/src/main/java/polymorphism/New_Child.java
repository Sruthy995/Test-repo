package polymorphism;

public class New_Child extends New_Parent 
{

	
	@Override
	public void multiplication(int a, int b) {
		// TODO Auto-generated method stub
		super.multiplication(3, 3);
		int c=a*b;
		System.out.println("child multiplication="+c);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		New_Child obj= new New_Child();
		obj.multiplication(5, 2);
	}

}
