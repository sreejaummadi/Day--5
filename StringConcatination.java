package com.codegnan.javafundamentals;

import java.util.Scanner;

public class StringConcatination {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		String d = "Sreeja";
		System.out.println(a + b + c + d);
		System.out.println(b+c+d+a);
		System.out.println(d+b+c+a);
		System.out.println(c+d+a+b);
	}

}
