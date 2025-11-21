package String_Example;

import inheritance_package.Multi_Intermediate;

public class Multi_Child extends Multi_Intermediate {
	public void difference(int a,int b)
	{
		int c=a-b;
		System.out.println("Difference= "+c);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Multi_Child obj1=new Multi_Child();
		obj1.display();
		obj1.sum(4, 6);
		obj1.difference(8, 2);
	}

}
