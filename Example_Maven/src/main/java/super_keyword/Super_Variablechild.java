package super_keyword;

public class Super_Variablechild extends Super_Variableparent
{
	String colour="White";
	public void display()
	{
	System.out.println(super.colour);
	System.out.println(colour);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Super_Variablechild obj=new Super_Variablechild();
		//System.out.println(obj.colour);
		obj.display();
		
	
	}

}
