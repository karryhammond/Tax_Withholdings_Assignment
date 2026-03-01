// Create a program that will calculate the weekly average tax withholding for a customer given the following weekly income guidelines:

// Income less than $500: tax rate 10%
// Incomes greater than/equal to $500 and less than $1500: tax rate 15%
// Incomes greater than/equal to $1500 and less than $2500: tax rate 20% 
// Incomes greater than/equal to $2500: tax rate 30% 

import java.util.Scanner;
class Withholdings {
	public static void main (String[] args) {
		Scanner src = new Scanner(System.in);
		
		System.out.println("Please enter your weekly income: ");
		double income = src.nextDouble();
		double rate = getTax(income);
		double tax = calculateWithholdings(income, rate);
		displayResult(income, tax);
		
	}
	
	public static double getTax(double income) {
		double rate;
		
		if (income > 2499) {
			rate = .30;		
		}
		else if (income > 1499) {
			rate =.20;
		}
		else if (income > 499) {
			rate = .15;
		}
		else {
			rate = .10;
		}
		return rate; 
	}
	
	public static double calculateWithholdings (double income, double rate) {
		return (income * rate);
	}
	
	public static void displayResult(double income, double tax) {
		System.out.println("Income: " + income);
		System.out.println("Withholdings: " + tax);
	}
}
