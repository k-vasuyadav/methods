package com.lanmethods;


public class Calculatinggst {
	int mobileprice=15000;
	long BankBalance=5000000000L;
	float gst=18.5f;
	double discount=12.5;
	double gstPrice=0;
	 static double Discount=0;
	static double totalprice;
		
	static double totaldiscount;
	
	     void mobilepricewithGST() {
	     gstPrice= mobileprice*  gst/100;
	     System.out.println("Actuall price of the mobile:"+mobileprice);
		 System.out.println("GST :"+gstPrice);
		
		
		
	}
	 void totalprice() {
		 totalprice= mobileprice+gstPrice;
		 System.out.println("Total price of the mobile including tax:" +totalprice);
		 
		 
	 }
	 
	 
	
	 void Discount() {
		   totaldiscount= (totalprice*discount/100);
		  
		  System.out.println("discount:"+totaldiscount);
	 }
	 void finalprice() {
		 double fp=totalprice-totaldiscount;
		 System.out.println("Final price of the mobile is:"+fp);
	 }

	 
	void main(String[] args) {
		mobilepricewithGST();
		 totalprice();
		 Discount();
		 finalprice();
		}

}
