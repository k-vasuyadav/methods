package com.javaConstructopkg;

public class Copy_constructor {
	String company;
	String model;
	double price;
	Copy_constructor(){
		
	}
	Copy_constructor(String company, String model, double price){
		this.company=company;
		this.model=model;
		this.price=price;
	}
	Copy_constructor(Copy_constructor cc){
		this.company= cc.company;
		this.model=cc.model;
		this.price=cc.price;
	}
public static void main(String[] agrs) {
	Copy_constructor cc= new Copy_constructor();
	cc.mobile_info();
	Copy_constructor cc1=new Copy_constructor("MOTOROLA","Edge 60pro",310000);
	cc1.mobile_info();
	Copy_constructor cc2= new Copy_constructor(cc1);
	cc2.mobile_info();
	
}
void mobile_info() {
	System.out.println("company of the moblie:"+company);
	System.out.println("model of the moblie:"+model);
	System.out.println("price of the moblie:"+price);

}
}
