package com.objects.methods;

public class Player2Driver {

	Player m1(int id) {

		Player p = new Player();

		if (id == 7) { //false
			p.id = 7;
			p.name = "dhoni";
			p.age = 40;
		} else if (id == 18) { // false
			p.id = 18;
			p.name = "kohli";
			p.age = 34;
		} else if (id == 45) { // true
			p.id = 45;
			p.name = "Rohit";
			p.age = 38;
		}
		return p;
	}


public static void main(String[] args) {
	Player2Driver d = new Player2Driver();
	Player p = d.m1(45);
	System.out.println(p.id + "--" + p.name + "--" + p.age);
}
}

