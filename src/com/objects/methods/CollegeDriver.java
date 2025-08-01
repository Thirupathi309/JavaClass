package com.objects.methods;

public class CollegeDriver {
	public College getCollege() {

		College c = new College();
		c.id = 101;
		c.name = "HITM";

		return c;
	}

	public static void main(String[] args) {
		CollegeDriver d = new CollegeDriver();
		College c = d.getCollege();
		System.out.println(c.id + "--" + c.name);

}
}
