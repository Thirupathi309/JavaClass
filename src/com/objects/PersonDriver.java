package com.objects;

public class PersonDriver {
	public Person getPerson() {
		Person p = new Person();
		p.id = 101;
		p.name = "Rani";
		p.age = 32;
		p.addrerss="Nellore";
		return p;
	}
	
	public static void main(String[] args) {
		PersonDriver d = new PersonDriver();
		Person p=d.getPerson();
		   System.out.println(p.id + "--" + p.name + "--" + p.age + "--" + p.addrerss);
 
}
}
