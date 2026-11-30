package uebung;

public class Schaltjahr {

	public static void main(String[] args) {
		System.out.println("2000 war ein Schaltjahr: " + schaltjahrTest(2000));
		System.out.println("1960 war ein Schaltjahr: " + schaltjahrTest(1960));
		System.out.println("2025 war ein Schaltjahr: " + schaltjahrTest(2025));
		System.out.println("1967 war ein Schaltjahr: " + schaltjahrTest(1967));
		System.out.println("1590 war ein Schaltjahr: " + schaltjahrTest(1590));


	}
	
	public static boolean schaltjahrTest (int jahr) {
		if(jahr%400 == 0) {
			return true;
		}else if(jahr%100 == 0) {
			return false;
		}else if(jahr%4 == 0) {
			return true;
		}else {
			return false;
		}
	}
}
