package com.java.constructors;

public class Student {
	int id;
	String name;
	int age;
	String gender;
	public Student(int id, String name, int age, String gender) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.gender = gender;
	
	System.out.println(this.id+"--"+this.name+"--"+this.age+"--"+this.gender);
}
public static void main(String [] args) {
	Student s1=new Student(1, "Raju", 20, "Male");
	Student s2=new Student(1, "Rani", 22, "Female");
}
}

