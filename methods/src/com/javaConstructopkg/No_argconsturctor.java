package com.javaConstructopkg;

public class No_argconsturctor {
	int id;
	String name;
	double sal;
	
	
	No_argconsturctor(){
		this.id=id;
		this.name=name;
		this.sal=sal;
		
	}
		public static void main(String[] args) {
			No_argconsturctor nr= new No_argconsturctor();
			nr.id=100;
			nr.name="VASU";
			nr.sal=52000;
		System.out.println("id:"+nr.id);
		System.out.println("name:"+nr.name);
		System.out.println("sal:"+nr.sal);

	}

}
