package com.javaintro;

public class Studentreview {
	int stuid;
	String stuname;
	String stucourse;
	protected void finalize()  {
    	System.out.println("finalized method");
    }

	public static void main(String[] args) {
		Studentreview t1 = new Studentreview();
		Studentreview t2 = new Studentreview();
		Studentreview t3 = new Studentreview();
		System.out.println(t1);
		System.out.println(t2);
		System.out.println(t3);
		System.out.println("main method started");
		System.out.println("main method ended");
		t1 = null;
		t2 = null;
		t3 = null;
		t2 =t1;
		t3 =t1;
		System.gc();

	}

}
