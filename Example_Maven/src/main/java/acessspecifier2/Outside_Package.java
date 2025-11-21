package acessspecifier2;

import acessspecifier.Acess_Specifier;

public class Outside_Package extends Acess_Specifier {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Outside_Package obj=new Outside_Package();
		 Acess_Specifier obj1=new  Acess_Specifier();
		obj.publicmethod();
		obj.protectedmethod();
		//obj.privatemethod() not visible outside the package
		//obj.defauldmethod()  not visible outside the package
		obj1.publicmethod();
		//obj1.protected() acess only through child class
		
	}

}
