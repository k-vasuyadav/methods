package com.javaConstructopkg;
//1. Create instance variables: id, name, and salary.
//2. Create a no-argument constructor that initializes default values.
//3. Create a constructor with two parameters: id and name.
//4. Create a constructor with three parameters: id, name, and salary.
//5. Create three objects using these constructors.
//6. Display all employee details.

public class Constructor_overloading {
	int Id;
	String name;
	double salary;
 
	Constructor_overloading(){
		Id=01;
		name="XXXXXXX";
		salary=000.00;
		System.out.println("id is:"+Id);
		System.out.println("name is:"+name);
		System.out.println("salary is:"+salary);

		
	}
	Constructor_overloading(int A, double B){
		System.out.println("id  is:"+A);

		System.out.println("salary is:"+B);

	}
	Constructor_overloading(int a, double b, String c){
		System.out.println("id is:"+a);
		System.out.println("name is:"+b);
		System.out.println("salary is:"+c);

		
		
		
	}
	public static void main(String[] args) {
		Constructor_overloading co= new Constructor_overloading();
		Constructor_overloading co2= new Constructor_overloading(02,78000.56);
		Constructor_overloading co3= new Constructor_overloading(03,92000.48,"vasu yadav");

		
		
	}

}
