package collectionpack;

import java.util.HashSet;
import java.util.Set;

public class Set_Operations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Set<String> s=new HashSet<String>();
s.add("A");
s.add("B");
s.add("C");
s.add("D");
System.out.println(s);
Set<String> name=new HashSet<String>();
name.add("Ann");
name.add("Ben");
name.add("Cen");
name.add("Den");
System.out.println(name);
System.out.println(s.addAll(name));
System.out.println(s);
System.out.println(s.contains("Den"));
System.out.println(s.containsAll(name));
System.out.println(s.isEmpty());
System.out.println(s.size());
name.add("Den");
System.out.println(name);
System.out.println(s.remove("D"));
System.out.println(s);
name.clear();
System.out.println(name);

	}

}
