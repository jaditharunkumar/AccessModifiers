package com.accessmodifier1;

public class TestDemo1 {

	// No-arg Constructors
	public TestDemo1() {
		System.out.println("Main");
	}

	int sid3 = 10;

	public int sid2 = 7;
	public String sname2 = "Dhoni";

	private int sid1 = 1;
	private String sname1 = "Rahul";

	protected int sid4 = 101;
	protected String sname4 = "Rohith";

	protected void ProtectedData() {
    	System.out.println(sid4);
    	System.out.println(sname4);
	}
	
	public void method1() {

		System.out.println("Method1 called");
	}

	void display() {
		System.out.println(sid3);
	}

// Generating Getter and Setters
	public int getSid1() {
		return sid1;
	}

	public void setSid1(int sid1) {
		this.sid1 = sid1;
	}

	public String getSname1() {
		return sname1;
	}

	public void setSname1(String sname1) {
		this.sname1 = sname1;
	}

	public static void main(String[] args) {
		System.out.println("Main method started test demo 1");
		TestDemo1 t1 = new TestDemo1();
		System.out.println(t1.sid1);
		System.out.println(t1.sname1);
		t1.method1();

		System.out.println(t1.sid2);
		System.out.println(t1.sname2);
		t1.method1();

	}
}

class Syntax {

	public static void main(String[] args) {
		System.out.println("Main method started test demo 1");
		TestDemo1 t1 = new TestDemo1();
		System.out.println(t1.getSname1());
		System.out.println(t1.getSid1());
		t1.method1();

		System.out.println(t1.sid2);
		System.out.println(t1.sname2);
		t1.method1();

		t1.setSid1(100);
		t1.setSname1("Virat");
		System.out.println(t1.getSid1());
		System.out.println(t1.getSname1());

		System.out.println("Main Method");

	}

}

class Test {
	public static void main(String[] args) {
		TestDemo1 t3 = new TestDemo1();
		t3.display();
		
		System.out.println(t3.sid4);
		System.out.println(t3.sname4);
		t3.ProtectedData();
	}

}
