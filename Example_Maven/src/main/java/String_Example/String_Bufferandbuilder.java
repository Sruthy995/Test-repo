package String_Example;

public class String_Bufferandbuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
StringBuffer sb=new StringBuffer("Hello");
System.out.println(sb);
StringBuilder sbs=new StringBuilder("Hi");
System.out.println(sbs);
//insert() insert a new string based on index
System.out.println(sb.insert(5,"World" ));
System.out.println(sb.insert(10,sbs ));
System.out.println(sb);
//append() add new string atlast or concat 2 string
System.out.println(sb.append("welcome"));
//replace() replace a string based on index 
System.out.println(sb.replace(5,10, "sruthy"));
//reverse() to reverse a string
System.out.println(sb.reverse());
StringBuffer sb1=new StringBuffer("bye");
System.out.println(sb1.reverse());
//delete() to delete a string
System.out.println(sb1.delete(1, 2));
StringBuffer s=new StringBuffer("adventure");
System.out.println(s.delete(0, 2));
}

}
