package com.javaConstructopkg;

public class Constructor_chaining {
	int id;
	String Emp_name;
	double Emp_salary;
	String dept;
	

	public Constructor_chaining(int id, String emp_name, double emp_salary, String dept) {
        this.id = id;
		this.Emp_name = emp_name;
		this.Emp_salary = emp_salary;
		this.dept = dept;
	}


	public Constructor_chaining(int id, String emp_name, double emp_salary) {
		System.out.println("four arg constructor called:");
		this(id,emp_name,emp_salary,"IT");
	}


	public Constructor_chaining(int id, String emp_name) {
		System.out.println("three arg constructor called:");
		this(id,emp_name,92000.000);
		
	}


	public Constructor_chaining(int id) {
		
		this(id,"vasu");
		System.out.println("two arg cons.. called:");
	}
 public Constructor_chaining() {
	 this(101);
	 System.out.println("one-arg cons.. called:");
 }

	public static void main(String[] args) {
		Constructor_chaining cn=new Constructor_chaining();
		cn.dispaly();
		
		Constructor_chaining cn1=new Constructor_chaining(101);
		cn1.dispaly();

	}
void dispaly() {
	System.out.println(" emplooyee id is :"+id);
	System.out.println(" emplooyee name is :"+Emp_name);
	System.out.println(" emplooyee salary is :"+Emp_salary);
	System.out.println(" emplooyee dept is :"+dept);

}
}
