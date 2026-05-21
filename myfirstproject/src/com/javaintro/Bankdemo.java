package com.javaintro;
//
//public class Bankdemo {
//	 int acc;
//	 String name;
//	 int balance;
//	 int phonenumber;
	 

//		t.balance=5000;
//		t.phno=121345678;
//		 void disply();
		
		
//		
//		System.out.println("bankdemo sn: " + t.sn);
//        System.out.println("Student name: " + t.name);

//		System.out.println("bankdemo balance: " + t.balance);
//        System.out.println("Student phonenumber: " + t.pnonenumber);
        

//        
//    }
//
//		  serial= num++;
	 
//		 serial=acc;
//	 }
	
	 
//	public static void main(String[] args) {
//		Bankdemo t = new Bankdemo();
//		t.name=
//Bankdemo(String name, int balance, long phonenumber) {



	
	public class Bankdemo {

	    // Static variable for auto increment
	    static int serial = 100;

	    int acc;
	    String name;
	    int balance;
	    long phonenumber;

	    // Constructor
	    Bankdemo(String name, int balance, long phonenumber) {
 

	        serial++;          // Increase serial number
	        acc = serial;      // Assign account number

	        this.name = name;
	        this.balance = balance;
	        this.phonenumber = phonenumber;
	    }

	    // Display method
	    void display() {
	        System.out.println("Account Number: " + acc);
	        System.out.println("Name: " + name);
	        System.out.println("Balance: " + balance);
	        System.out.println("Phone Number: " + phonenumber);
	        System.out.println();
	    }

	    // Main method
	    public static void main(String[] args) {

	        // Creating objects
	        Bankdemo t1 = new Bankdemo("Sam", 5000, 1213456789L);
	        Bankdemo t2 = new Bankdemo("John", 7000, 9876543210L);
	        Bankdemo t3 = new Bankdemo("David", 9000, 9988776655L);

	        // Displaying details
	        t1.display();
	        t2.display();
	        t3.display();
	    }
	}
