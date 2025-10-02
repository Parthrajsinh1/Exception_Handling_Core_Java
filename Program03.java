package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program03 {
	static void div(int a, int b) {

		int res = a / b;
		System.out.println(res);

	}

	public static void main(String[] args) {
		int a,b;
		
		// try with resources to close resources automatically
		try(Scanner sc = new Scanner(System.in);) { 
			
			System.out.println("Enter 1 : ");
			a=sc.nextInt();
			System.out.println("Enter 2 : ");
			b=sc.nextInt();
			div(a,b);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			System.out.println("Inside finally");
		}


		System.out.println("_________________________________ ");
	}

}
