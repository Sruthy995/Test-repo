package super_keyword;

public class Super_Constructorchild extends Super_Constructorparent 
{
public Super_Constructorchild()
{
	super(3,6);

	System.out.println("This is a child constructor");
}
public Super_Constructorchild(int c,int d)
{
	super();
	int e=c-d;
	System.out.println("Difference = "+e);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Super_Constructorchild  obj1=new Super_Constructorchild();
		//Super_Constructorparent obj2=new Super_Constructorparent(2,4);
		
		
		Super_Constructorchild  obj3=new Super_Constructorchild(3,2);
	}

}
