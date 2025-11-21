package aggregation;

public class Agg_Child {
	
String subject;
int mark;
Agg_Parent ref;
public Agg_Child(String subject,int mark,Agg_Parent ref)
{
	this.subject=subject;
	this.mark=mark;
	this.ref=ref;
}
public void display() 
{
	System.out.println("Subject- " +subject+"\n Mark- " +mark);
	System.out.println("Name-"+ref.name+" Age-"+ref.age);
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Agg_Parent obj1=new Agg_Parent("SRUTHY",29);
		 Agg_Child obj2=new  Agg_Child("SCIENCE",50,obj1);
		obj2.display();
		
	}

}
