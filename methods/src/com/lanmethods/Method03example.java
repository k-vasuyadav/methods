package com.lanmethods;
import java.util.Scanner;
public class Method03example {

	 void main(String[] args) {
	/// The below object is helping to read the data from the console by using

		Scanner sc= new Scanner(System.in);
		
		///reading data from console;
		
		System.out.println("enter your first name:");
		String fn= sc.nextLine();
		System.out.println("enter your last name:");
		String ln=sc.next();		
        System.out.println("helloo!!!"+fn+ln);


            sc.nextLine();
            
	  
	  System.out.println("Enter your age mr:");
	  int age=sc.nextInt();
	  
	  System.out.println("Enter your mother first name");
      String mfn=sc.next();
	  System.out.println("Enter your mother last name");
         String mln=sc.next();
         
         
         System.out.println("Enter your father First name:");
         String ffn=sc.next();
         System.out.println("Enter your father last name");
         String fln=sc.next();
         
         
         System.out.println("Please enter your height");
         float h=sc.nextFloat();
         System.out.println("please enter your weight");
         double w=sc.nextDouble();
      
      
		///calling of getfullname;

	      getfullname(fn,ln);
	      ///calling age of the person;
	        getage(age);
	        
	      ///calling father name;
	        getfathername(ffn,fln);
	        
	        ///calling mother name;
	        getmothername(mfn,mln);
	        ///calling the height and weight;
	        height(h);
	        ///calling the weight of the person;
	         weight(w);
	        



	}
 void getfullname(String fn, String ln) {
	 String fullname=fn+" "+ln;
	 System.out.println("my full name is:"+fullname);
	 
 }
  void getage(int age) {
	  System.out.println("my age is:"+age);
  }
  void getmothername( String mfn, String mln) {
	  String mothername= mfn+" "+mln;
	  System.out.println("mother name is:"+mothername);
	  
	  
  }
  void getfathername( String ffn, String fln) {
	  String fathername=ffn+" "+fln;
	  System.out.println("my father name is "+fathername);
			  }

  
  void height(float h) {
	  System.out.println("height is :"+h);
  }
  
  void weight(double w) {
	  System.out.println("weight is:"+w);
	 
  }
}
 