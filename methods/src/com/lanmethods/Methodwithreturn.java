package com.lanmethods;

import java.util.Scanner;

/// WITH RETURN TYPE AND NO PARAMETERS
public class Methodwithreturn {
	Scanner sc=new Scanner(System.in);

	 void main(String[] args) {
		 System.out.println("main method started");
		double basic=basicsalary();
		double hra=houserentallowance();
		float fc=foodcoupons();
		int sL=specialLTA();
		double gr=gratiuty();
		
		double Total_salay=basic+hra+fc+sL+gr;
		System.out.println("Total Salary is :"+Total_salay);
		
		
		System.out.println("main method ended");
		
		
		
		
		
		
	}
  double basicsalary() {
	 double basicsalary=0;
	 System.out.println("enter your basic salary:");
	 basicsalary=sc.nextDouble();
	 return basicsalary;
 
 }
  
  double houserentallowance() {
	  double hra=0;
	  System.out.println("Enter your hra");
	  hra=sc.nextDouble();
	  return hra;
  }
  
  float foodcoupons() {
	  System.out.println("Enter your amount of food coupon");
	  return  sc.nextFloat();
	  
  }
  int specialLTA() {
	  System.out.println("Enter your amount of SpeciaLTA:");
	  return sc.nextInt();
	  
  }
   double gratiuty() {
	    double gr=0;
	    System.out.println("enter your gratiuty amount");
	    gr=sc.nextDouble();
	    return gr;
   }
}
