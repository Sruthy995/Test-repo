package super_keyword;

public class Super_Methodchild extends Super_Methodparent
{
	public void show()
	{
		this.print();
		super
		.display();
		super.sum(2, 3);
		System.out.println("Hi");
		
	}
	public void print()
	{
		System.out.println("sruthy");
	}



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Super_Methodchild obj=new Super_Methodchild();
		//obj.display();
		obj.show();
	}

}
