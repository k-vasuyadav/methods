package com.javaConstructopkg;
///Create a Book class with instance variables title (String) and price (double). 
/// Write a parameterized constructor where the parameter names 
/// are identical to the instance variable names, and write a display() method to print the book details.

public class Constructorlabtask_01 {
	String tittle;
	double price;
	Constructorlabtask_01(String tittle, double price){
		this.tittle=tittle;
	 this.price=price;
	}
	public static void main(String[] args) {
		
	Constructorlabtask_01 bp=new Constructorlabtask_01("lookback", 525);
	bp.dispaly();
	}
  void dispaly()
  {
	  System.out.println("tittle of the book is:"+tittle);
	  System.out.println("price of the book is:"+price);

  }
}