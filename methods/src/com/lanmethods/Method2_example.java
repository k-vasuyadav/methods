package com.lanmethods;
///NO return type with parameters with parameters
import java.lang.Math;

public class Method2_example {
    void main(String[] args) {
		System.out.println("main class execution stared here");
		 ///calling of methods
		addition(10,25);
		subtraction(589, 444);
		product(459,586);
		division (755856.256,1515.26484 );
		modulus(45,4);
		floordivison(1124,14);		
		
}
        void addition(int a,int b) {
        	System.out.println("addition called:");
        	System.out.println("addtion of given numbers is:"+ (a + b));
        	
        }
        
        void subtraction(int a, int b){
        	System.out.println("Subtraction method called");
        	System.out.println("Subtraction of given numbers is:"+(a-b));
        	
        }
        void product(float a, double b) {
        	System.out.println("mutlipliction method called");
        	System.out.println("product of given numbers is :"+ a*b);
        	
        }
        void division (double a, double b) {
        	System.out.println("Divison method called");
        	System.out.println("Division of given number is :"+a/b);
        }
        void modulus(int a, int b) {
        	System.out.println("modulus method called");
        	System.out.println("modulud of two numbers is :"+a%b);
        }
        void floordivison(int a,int b) {
        	System.out.print("Floordivision method called");
        	System.out.println("Floor divison of two numbers is:"+ Math.floorDiv(a,b));
        }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
}



