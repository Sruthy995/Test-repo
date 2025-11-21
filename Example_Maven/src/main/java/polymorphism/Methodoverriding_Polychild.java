package polymorphism;

public class Methodoverriding_Polychild extends Methodoverriding_Polparent  
{ 
	public void sum(int a,int b)
{
		super.sum(3, 2);
	int c=a-b;
	System.out.println("difference ="+c);
}
	public float multiplication(float a,float b)
	{
		System.out.println("Multiplication parent="+super.multiplication(4f, 3f));
		float c=a*b;
	return c;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Methodoverriding_Polychild obj=new Methodoverriding_Polychild();
		obj.sum(5, 4);
		//obj.sum(3, 1);
		System.out.println("multiplication child="+obj.multiplication(2f, 5f));
	}

}
