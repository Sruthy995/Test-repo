package acessspecifier;

public class Acess_Specifier {
	public void publicmethod()
	{
		System.out.println("This is a public method");
	}
	private void privatemethod()
	{
		System.out.println("This is a private method");
	}
	protected void protectedmethod()
	{
		System.out.println("This is a protected method");
	}
	void defaultmethod()
	{
		System.out.println("This is a default method");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Acess_Specifier obj=new Acess_Specifier();
		obj.publicmethod();
		obj.privatemethod();
		obj.protectedmethod();
		obj.defaultmethod();
		
	}

}
