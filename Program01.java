package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program01 {
	static void div(int a, int b) {

		int res = a / b;
		System.out.println(res);

	}

	public static void main(String[] args) {
		int a,b;
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter 1 : ");
			a=sc.nextInt();
			System.out.println("Enter 2 : ");
			b=sc.nextInt();
			div(a,b);
		}
		catch(ArithmeticException | InputMismatchException e){
			if(e instanceof ArithmeticException)
				System.out.println("Arithmetic exception occur -> / 0 is not allowed !");
			if(e instanceof InputMismatchException) {
				System.out.println("Wrong input !");
			}
		}

		System.out.println("_________________________________ ");
	}

}
