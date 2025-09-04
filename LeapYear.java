package com.codegnan.javafundamentals;

import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Year");
		int year=sc.nextInt();
		String Result = year%4==0?"LeapYear":"Not LeapYear";
		System.out.println(Result);
	}
}
