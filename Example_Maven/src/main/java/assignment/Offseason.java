package assignment;

public class Offseason extends  Onseason
{
	public void discount()
	{
		super.discount();
		double  discount=price*0.15;
	System.out.println("Discount in offseason="+discount);
	}

	public static void main(String[] args) {
		 
		// TODO Auto-generated method stub
		Offseason obj=new Offseason();
		obj.discount();
	}

}
