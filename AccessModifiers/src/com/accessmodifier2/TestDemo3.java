package com.accessmodifier2;
import com.accessmodifier1.TestDemo1;

public class TestDemo3 {

	public static void main(String[] args) {
		TestDemo1 t2 = new TestDemo1();
		System.out.println(t2.getSname1());
		System.out.println(t2.sid2);
		System.out.println(t2.sname2);
		t2.method1();

	}
}
