package review;

public class Test 
   {
	//StringBuffer sb=new Stringbuffer("Hello");
	//Stringbuffer sb1=new Stringbuffer("Hi");
	

	// TODO Auto-generated method stub

	public static void main(String[] args) 
	

	// TODO Auto-generated method stub
	{
	
	StringBuffer sb=new StringBuffer("Hello");
	StringBuffer sb1=new StringBuffer("Hi");
		// TODO Auto-generated method stub
	System.out.println(sb.insert(3,"sruthy"));
	System.out.println(sb.append(sb1));
	System.out.println(sb.replace(2, 5, "cat"));
	System.out.println(sb.reverse());
	System.out.println(sb.delete(2, 4));
	}
}
