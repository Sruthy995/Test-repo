package collectionpack;

import java.util.ArrayList;
import java.util.List;

public class Collectionclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
List<String> Li=new ArrayList<String>();
System.out.println(Li);
//add();--------add elements in the collection
Li.add("Blue");
Li.add("Red");
Li.add("Green");
Li.add("Blue");
System.out.println(Li);
//index();----------------to return index of element
System.out.println(Li.indexOf("Green"));
System.out.println(Li.indexOf("Blue"));
//lastindex();------------return index ,if there is repetation show last index
System.out.println(Li.lastIndexOf("Blue"));
System.out.println(Li.indexOf("White"));
//contains();-------------to check whether an element is present or not ,if it is present print "True"
System.out.println(Li.contains("Red"));
//remove();-----------------------to remove an index
//System.out.println(Li.remove("Red"));

System.out.println(Li.remove(2));
System.out.println(Li);
//get();--------------------get the element by using index position
System.out.println(Li.get(1));
for(int i=0;i<3;i++)
{
	System.out.println(Li.get(i));
}
for(String a:Li)
{
	System.out.println(a);
}
	}

}
