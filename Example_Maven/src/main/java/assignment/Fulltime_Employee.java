package assignment;

public class Fulltime_Employee extends Contractor{
	

	@Override
	public void Employee(int paymentperhr) {
		// TODO Auto-generated method stub
		super.Employee(paymentperhr);
		int fulltimesalary=paymentperhr*8;
		System.out.println("Fulltime Salary="+ fulltimesalary);
	}

	public static void main(String[] args) {
		Fulltime_Employee obj=new Fulltime_Employee();
		obj.Employee(1000, 5);
		obj.Employee(1000);
		
		// TODO Auto-generated method stub

	}

}
