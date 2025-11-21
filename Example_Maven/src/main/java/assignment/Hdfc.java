package assignment;

public class Hdfc implements Rbi

{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		 Hdfc obj=new  Hdfc();
		 obj.recurringdeposit(10000, 12);
	}



	@Override
	public void recurringdeposit(double amount, int duration) {
		// TODO Auto-generated method stub
		double maturirityamount=(amount*duration)+(amount*duration*(duration+1)/2.0)*(interestrate/100)*(1.0/12);
	
			System.out.println("Amount="+amount);
			System.out.println("Durtion="+duration);
			System.out.println("Interest Rate="+interestrate);
			System.out.println("Maturirity Amount="+maturirityamount);
	}

}
