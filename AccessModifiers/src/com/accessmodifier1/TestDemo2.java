package com.accessmodifier1;

public class TestDemo2 {

	public static void main(String[] args) {
		System.out.println("Main method started from TestDemo1");
	
		TestDemo1 t1 = new TestDemo1();
//	    The Data is private in TestDemo1
//		System.out.println(t1.sid1);
	
		System.out.println(t1.sname2);
		t1.method1();
	
	}

}
