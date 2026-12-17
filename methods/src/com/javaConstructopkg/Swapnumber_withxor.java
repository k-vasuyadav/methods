package com.javaConstructopkg;
import java.util.*;
public class Swapnumber_withxor {

	public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a value of a:");
		int a= sc.nextInt();
        System.out.println("Enter a value of b:");
		int b= sc.nextInt();
		System.out.println("a and b value before swapping:");
		System.out.println("a  value before swapping is :"+a);
		System.out.println("b value before swapping is :"+b);
		
		a=a^b;
		b=a^b;
		a=a^b;
		
		//System.out.println("a and b value after swapping:");
		
		System.out.println("a  value after  swapping is :"+a);
		System.out.println("b value after swapping is :"+b);




		
	}

}
