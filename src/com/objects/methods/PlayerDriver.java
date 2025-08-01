package com.objects.methods;

public class PlayerDriver {
	// Take driver class to print Player Data
		void print (Player p) {
			System.out.println(p.id +"--"+ p.name+""+p.age);
		}

			public static void main(String[] args) {	
				Player p = new Player ( );
				p.id=101;
				p.name="raju";
				p.age=25;
				
				PlayerDriver d = new PlayerDriver( );
				d.print (p);
			}

	}


