package com.objects.methods;

public class UniversityDriver {
	String m2() {
		String s = "hello";
		return s;
	}

	static University m1(int id) {
		University u = new University();
		if (id == 101) {
			u.id = 101;
			u.name = "Oxford";
		} else if (id == 102) {
			u.id = 102;
			u.name = "Standford";
		}
		return u;
	}

public static void main(String[] args) {
	UniversityDriver d=new UniversityDriver();
	University u = d.m1(101);
	System.out.println(u.id + "--" + u.name);
	String str = d.m2();
	System.out.println(str);
}
}
