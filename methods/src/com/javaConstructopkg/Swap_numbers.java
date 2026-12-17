package com.javaConstructopkg;
/*Write a Java program to swap two numbers using a temporary variable.
 
 * Read two numbers from the user and display the values before and after swapping.
 */
import java.util.Scanner;
public class Swap_numbers {

 public static void main(String[] args) {
	
	 int temp;
	 
	
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Enter a value?");
	  int a1=sc.nextInt();
	 System.out.println("Enter b value?");
	  int b1=sc.nextInt();
	  a1 = a1 + b1;// without using temporary variable
      b1 = a1 - b1;
      a1 = a1 - b1;
      
	 System.out.println("swapping a to  b values then ");
    /* temp=a1;
     a1=b1;   //with is using temp variable;
     b1=temp;*/
	 System.out.println("value of a after swapping:"+a1);
	 System.out.println("value of a after swapping:"+b1);
}
 
 }
