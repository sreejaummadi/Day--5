package com.codegnan.javafundamentals;

import java.util.Scanner;

public class EvenOrOdd {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A number");
		int num = sc.nextInt();
		String result = num%2==0?"Even number":"Odd Number";
		System.out.println(result);
		sc.close();
	}

}
