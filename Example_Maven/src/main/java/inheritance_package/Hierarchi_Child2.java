package inheritance_package;

public class Hierarchi_Child2 extends Hierarchi_Parent

	{
	public int sum(int a,int b)
	{
		int c=a+b;
	return c;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hierarchi_Child2 obj1=new Hierarchi_Child2();
		obj1.multi(4, 3);
		System.out.println("sum= "+obj1.sum(3, 3));
	
	}

}
