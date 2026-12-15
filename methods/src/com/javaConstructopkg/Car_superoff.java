package com.javaConstructopkg;

public class Car_superoff {
	String brand;
	String model;
	int year;
	
	public Car_superoff(String brand) {
		this(brand, "landcursuer");//calling two-arg constructor;
	}
	public Car_superoff(String brand, String model) {
		System.out.println("two arg constructor called:");
		this(brand,model,2026);//calling three constructor;

	}
	public Car_superoff(String brand, String model, int year) {
		System.out.println("Three arg constructor called:");
        this.brand=brand;
        this.model=model;
        this.year=year;
	}
	Car_superoff(){
		System.out.println("one arg constructor caleed");
		this("Toyato");//calling one-arg constructor;
	}
	public static void main(String[] args) {
		Car_superoff cr=new Car_superoff();
		cr.carinfo();
	}
void carinfo() {
	System.out.println("Brand of the car:"+brand);
	System.out.println("Model of the car:"+model);
    System.out.println("year of the car:"+year);
}
}
class car extends Car_superoff{
	/// default constructor will automatically call the super class no_args constructor.
	car(String brand, String model, int year){
		this.brand= brand;
		this.model=model;
		this.year=year;
	}
	car(){
		super("suzuki","swift",2025);//calling parent class with obj 2 
	}
	public static void main(String[] args) {
		car c=new car("HONDA","CRETA",2026);
	     c.car_info();
	     car c1=new car("suzuki","swift",2025);
	     c1.car_info();
		
		}
void car_info() {
	System.out.println("Brand of the car:"+brand);
	System.out.println("Model of the car:"+model);
    System.out.println("year of the car:"+year);
}}


















