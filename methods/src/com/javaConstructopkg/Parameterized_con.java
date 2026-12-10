package com.javaConstructopkg;

public class Parameterized_con {
	int a;
	int b;
	static int sum;
	static int sub;
	static int product;
	

	public static void main(String[] args) {

	System.out.println("main method started");
	Parameterized_con pr=new Parameterized_con();
	int sum =pr.addition(12,10);
	int diff =pr.subtraction(sum,10);
	int mul=pr.mul(diff,10);
	
	int div=pr.division(mul,12);
	
	}
  
	
	int addition (int a, int b){
		int sum;

		sum=a+b;
		System.out.println("sum of a and b is :"+sum);
	
	return sum;
	
}
	int subtraction(int sum, int c) {
		int sub;
		sub=sum-c;
		System.out.println("sub of sum and c+o is :"+sub);
		return sub;
	}
	
	int mul(int sub,int d) {
		int product;
		product=sub*d;
		System.out.println("product of sub and d is:"+product);
		return product;
	}
	int division(int mul,int E) {
		int div;
		div=mul/E;
		System.out.println("divison of product and E:"+div);
		return div;
	}
}
