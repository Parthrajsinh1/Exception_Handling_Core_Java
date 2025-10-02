package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program02 {
	static void div(int a, int b) {

		int res = a / b;
		System.out.println(res);

	}

	public static void main(String[] args) {
		int a,b;
		Scanner sc = new Scanner(System.in);
		try {
			
			System.out.println("Enter 1 : ");
			a=sc.nextInt();
			System.out.println("Enter 2 : ");
			b=sc.nextInt();
			div(a,b);
		}
		catch(Exception e) { //generic catch block
			e.printStackTrace();
		}
		finally { // to close resources manually
			System.out.println("Inside finally");
			sc.close();
		}

		System.out.println("_________________________________ ");
	}

}
