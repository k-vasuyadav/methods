
//method with return and no parameters;;;;;;
package com.lanmethods;

///1. Student Details
//Create a program that asks for:
///Student first name
/// Last name
///Age
/// Roll number
///College name
/// Course
/// Percentage
//Create separate methods to display:
/// Full name
/// Age
///Roll number
/// College and course
/// Percentage
/// 
import java.util.Scanner;
public class Studentdetailsprgm1 {
	public static void main(String[] args) {
		Studentdetailsprgm1 st=new Studentdetailsprgm1();

		
		Scanner sc=new Scanner(System.in);

		
		System.out.println("Enter Student First name:");
		String  fn=sc.next();
		System.out.println("Enter student lastname:");
		String ln=sc.next();
		sc.nextLine();

		
		
		System.out.println("Enter roll number:");
		int rn=sc.nextInt();
		sc.nextLine();
		

		
		
		System.out.println("Enter college  name:");
		String cn=sc.nextLine();
		

		
		System.out.println("Enter your Course details:");
		String c=sc.nextLine();

		
	
		
		 
		System.out.println(" Enter your gender:");
		char gender=sc.next().charAt(0);
		
		
		System.out.println("enter your garde:");
		String grade=sc.next();
		
		st.fullname(fn,ln);
         st.rollnumber(rn);
         st.College( cn);
         st.course( c) ;
         st.percentage(grade);
         st.gender(gender);
         
         
		

		
	}
 void fullname(String fn,String ln) {
	 String fullname= fn+" "+ln;
	 System.out.println("Student full name:"+ fullname); 
	 
 }
	 void rollnumber(int a) {
		 System.out.println("Student roll no:"+a);
		 
 }
	 void College(String cn){
		 System.out.println("college name is:"+cn);
		 
	 }
	 void course(String c) {
		 System.out.println("course of student:"+c);
	 }
	  void percentage(String grade) {
		 System.out.println("student percentage is:"+grade);
		  
		 }
	  void gender(char gen) {
		  if (gen=='m'||gen== 'M') {
			  System.out.println("gender is male");
		  }
		  else if
			  (gen=='f'||gen== 'F') {
			  System.out.println("gender is female");
		  }
		  else {
			  System.err.println(" Gender value is Invalid please give proper input for the gender!!!");
			  
		  }
		  
	  }
}
