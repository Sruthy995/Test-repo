package collectionpack;

import java.util.ArrayList;
import java.util.Iterator;

public class Arraylistclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ArrayList <String> month=new ArrayList<String>();
month.add("JANUARY");
month.add("FEBRUARY");
month.add("MARCH");
month.add("APRIL");
System.out.println(month);
ArrayList <String> subject=new ArrayList<String>();
subject.add("ENGLISH");
subject.add("PHYSICS");
subject.add("MATHS");
subject.add("BIOLOGY");
System.out.println(subject);
//addall();----------------------combine elements of 2 list
System.out.println(month.addAll(subject));
System.out.println(month);
// containsall();------------------------------to check whether a list is present in another list
System.out.println(month.containsAll(subject));
System.out.println(subject.containsAll(month));
//isEmpty();----------------------------to check list is empty or not
System.out.println(month.isEmpty());
//size();---------------------------to check size
System.out.println(month.size());
//iterator()
Iterator<String> it=month.iterator();
while(it.hasNext())
{
	System.out.println(it.next());
}
		it.remove();
		System.out.println(month);
	
	}

}
