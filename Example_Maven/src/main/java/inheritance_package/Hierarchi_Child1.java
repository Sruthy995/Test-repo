package inheritance_package;

public class Hierarchi_Child1 extends Hierarchi_Parent
{
	public void display()
	{
		System.out.println("Hi");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hierarchi_Child1 obj=new Hierarchi_Child1();
obj.multi(3, 4);
obj.display();
	}
}
