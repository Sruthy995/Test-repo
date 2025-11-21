package assignment;

public class Address {
	Student ref;
	String address;
	
	public Address(String address,Student ref)           
	{
		this.ref=ref;
        this.address=address;
	}
	
public void display()
{

	
	System.out.println("NAME-"+ref.name+"\n"+"ROLL NUMBER-"+ref.rollno);
	System.out.println("ADDRESS-"+address);
}

public static void main(String[] args) {
		// TODO Auto-generated method stub
	Student obj1=new Student("Sruthy",45);
	Address obj2=new Address("Staying at Trivandrum",obj1);
	obj2.display();
}
	}
