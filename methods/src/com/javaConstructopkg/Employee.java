package com.javaConstructopkg;
/*Create an "Employee" class with "employeeId", "employeeName", and "salary". Create a parameterized 
constructor and a copy constructor to copy the details of an existing employee into a new object. Generate
a unique employee ID for every new object using a static counter.*/


public class Employee {
	static int id=0;
	int employeeId;
	String employeeName;
	double salary;
	
	Employee(String employeeName,double salary){
		this.employeeId=++id;
		this.employeeName=employeeName;
		this.salary=salary;
	}
	Employee(Employee e,String name){//copy constructor
		this.employeeId=++id;
		this.employeeName=name;
		this.salary=e.salary;
	}
	
	void dis() {
		System.out.println("empid: "+ employeeId);
		System.out.println("empname: "+employeeName);
		System.out.println("emp salary:"+salary);
	}
	public static void main(String[] args) {
		Employee e=new Employee("om prakash",52000);
		Employee e1=new Employee("Ashis ",50000);
		Employee e2=new Employee(e,"Mahesh");
        Employee e3=new Employee("Nithin",520000);
 
		e.dis();
		e1.dis();
		e2.dis();
		e3.dis();
	}

}
