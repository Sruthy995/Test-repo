package encapsulation;

public class Encap_Child {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Encap_Parent obj=new Encap_Parent();
		obj.setName("SRUTHY");
		System.out.println(obj.getName());
		obj.setAge(29);
		System.out.println(obj.getAge());
	}

}

