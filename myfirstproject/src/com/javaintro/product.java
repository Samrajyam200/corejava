package com.javaintro;

public class product {
	String Storename="abc";
	String productname;
	int productid;
	int productprice;
	
	void main1() {
        System.out.println("storename: " + Storename);
        System.out.println("productname: " + productname);
        System.out.println("productid: " + productid);
        System.out.println("productprice: " + productprice);
        
 
	}

	public static void main(String[] args) {
		product t = new product();
		//t.storename="abc";
		t.productname="lmn";
		t.productid=101;
		t.productprice=2000;
		t.productname="sam";
		t.productid=102;
		t.productprice=5000;
		t.main1();
		t.main1();
		
	}

}
