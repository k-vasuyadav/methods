package com.lanmethods;
//area of circle=pI*R*R
//area of square=S*S
//area of rectangle=L*B
//ares of triangle=o.5*b*h



import java.util.Scanner;

public class Methodwithretunandpara02 {
	 void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter radius of circle");
		double radius= sc.nextDouble();
		double aoc=aoc(radius);
		System.out.println("Area of circle is :"+aoc);
		  
		  System.out.println("enter side of the squre");
		  float side=sc.nextFloat();
		  float aos=aos(side);
		  System.out.println("Area of squre is:"+aos);
		  
		  System.out.println("Enter lenghth of rectangle:");
		  double l=sc.nextDouble();
		  System.out.println("Enter breadth of rectangle:");
		  double b=sc.nextDouble();
		  double aorec=aorec(l,b);
		  System.out.println("Area of rectangle:"+aorec);
		  
		  System.out.println("Enter height of traingle");
			  int h=sc.nextInt();
		  System.out.println("Enter base of traingle");
		   int ba=sc.nextInt();
		   double aot=aot(h,ba);
		   System.out.println("Area of traingle is :"+aot);
		   
		  
	}
  double aoc(double radius) {
	  return Math.PI*radius*radius;//we can directly return the value
  }
  
  float aos(float side) {
	  side=side*side;//value with variable;
	  return side;
  }
  
  double aorec(double l,double b) {
	  double ar;
	  ar=l*b;
	  return ar;
  }
   double aot(int h,int ba) {
	   return 0.5*ba*h;
   }
   
}