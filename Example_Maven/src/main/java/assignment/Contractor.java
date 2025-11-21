package assignment;

public class Contractor extends  Salary_Parent
{
	int paymentperhr;
	int workinghr;

public void Employee(int paymentperhr,int workinghr) 
{
	// TODO Auto-generated method stub
	{
	this.paymentperhr=paymentperhr;	
	this.workinghr=workinghr;
	int salary=paymentperhr*workinghr;
	System.out.println("salary="+salary);
	}
}

public void Employee(int paymentperhr)
{
this.paymentperhr=paymentperhr;

	// TODO Auto-generated method stub
	
}
}
