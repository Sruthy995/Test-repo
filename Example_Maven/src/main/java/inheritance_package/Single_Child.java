package inheritance_package;

public class Single_Child extends Single_Parent
{
public void sum(int a,int b)
{
	int c=a+b;
	System.out.println("sum= "+c);
	
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Single_Child obj=new Single_Child();
Single_Parent obj1=new Single_Parent();
obj.sum(9, 5);
obj.example();
obj.display(2.2f);
obj1.example();
obj1.display(1.2f);
//obj1.sum(2,3); we cannot access child class property by creating parent class object
	}

}

