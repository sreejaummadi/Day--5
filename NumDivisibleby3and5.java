package com.codegnan.javafundamentals;

import java.util.Scanner;

public class NumDivisibleby3and5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		String result = num%3==0 && num%5==0 ? (num+" is divible by both 3 and 5") :(num + " Not divible by both");
		System.out.println(result);
		sc.close();

	}

}
