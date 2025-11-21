package String_Example;

public class String_Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s1="HELLO";
System.out.println(s1);
String s2=new String("Hi");
System.out.println(s2);
//length() determine length
System.out.println("Lenth of s1= "+s1.length());
//concat to add new string
System.out.println("adding strings="+s1.concat(s2));
System.out.println(s1);
//charAt used to return a character by using index
System.out.println("Index 3 of s1 is = " + s1.charAt(3));
//contains to check whether a character or word
String a="My name is Sruthy";
System.out.println(a);
System.out.println("checking word Sruthy is " +a.contains("Sruthy"));
System.out.println(s1.contains(s2));
String b="java";
String c="java";
String d="Java";
String e="selenium";
//eqauls() to check whether 2 strings are equal or not
System.out.println(b.equals(c));
System.out.println(b.equals(d));
System.out.println(b.equals(e));
//equalIgnorecase() to compare 2 string and ignore case
System.out.println(b.equalsIgnoreCase(d));
//toUppercase covert lowercase letter to uppercase letter
System.out.println(b.toUpperCase());
//toLowercase() to covert uppercase to lowecase
System.out.println(d.toLowerCase());
//isEmpty() to check whether a string is empty or not
System.out.println(b.isEmpty());
String f="";
System.out.println(f.isEmpty());
//valueOf() to convert any datatype to string
int z=10;
System.out.println(String.valueOf(z));
String y1="Manual";
String y2="Manual";
String y3=new String("Manual");
System.out.println(y1.equals(y2));
System.out.println(y1==y2);
System.out.println(y1.equals(y3));
System.out.println(y1==y3);
String x="My name is Sruthy";
System.out.println(x);
System.out.println(x.contains("sruthy"));
}
}