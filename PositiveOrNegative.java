package com.codegnan.javafundamentals;

import java.util.Scanner;

public class PositiveOrNegative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number");
		int num=sc.nextInt();
		String result = num>0?"positive Number":"Negative Number";
		System.out.println(result);
	}
}