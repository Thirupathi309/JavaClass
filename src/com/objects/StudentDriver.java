package com.objects;
public class StudentDriver {
	void print(Student s) {
		System.out.println(s.id + "  " + s.name);
	}
	public static void main(String[] args) {
				Student s = new Student();
				        s.id = 101;
				        s.name = "raju";
				
				StudentDriver d = new StudentDriver();
				              d.print(s);
			}

			
			}

		
	