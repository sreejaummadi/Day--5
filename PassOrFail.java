package com.codegnan.javafundamentals;

import java.util.Scanner;

public class PassOrFail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Marks");
		int marks =sc.nextInt();
		String result = marks>35 ? "Pass" : "Fail";
		System.out.println(result);

	}

}
