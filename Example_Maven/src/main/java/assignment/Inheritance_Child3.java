package assignment;

public class Inheritance_Child3 extends Inheritance_Child2  
{
public void salaryslip()
{
	System.out.println("Basic pay="+basicpay);
	System.out.println("Deduction"+deduction);
	System.out.println("hra="+hra);
	System.out.println("pf="+pf);
	System.out.println("Bonus="+bonus);
	System.out.println("Total Salary="+salary);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Inheritance_Child3 obj=new Inheritance_Child3();
		obj.show();
		obj.display();
		obj.total();
		obj.salaryslip();
	}
}
