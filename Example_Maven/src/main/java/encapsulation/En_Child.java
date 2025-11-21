package encapsulation;

public class En_Child {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		En_Parent obj=new En_Parent();
		obj.setSubject("PHYSICS");
		System.out.println(obj.getSubject());
		obj.setMark(45);
		System.out.println(obj.getMark()
				);
	}

}

