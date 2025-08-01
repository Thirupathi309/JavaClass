package com.objects;
	public class EmployeeDriver {

		void print(Employee e) {
			System.out.println(e.id + "--" + e.salary);
			//System.out.println(e.id);
			//System.out.println(e.salary);
		}
		
		public static void main(String[] args) {
			EmployeeDriver d = new EmployeeDriver();
			
			Employee e = new Employee();
			e.id = 101;
			e.salary = 15000.00;
			
			d.print(e);
		}

		}

