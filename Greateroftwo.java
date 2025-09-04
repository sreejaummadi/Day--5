package com.codegnan.javafundamentals;
import java.util.Scanner;
public class Greateroftwo {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Num1");
		int num1 = sc.nextInt();
		System.out.println("Enter Num2");
		int num2=sc.nextInt();
		String result = num1 > num2 ? (num1 +" is Greater") : (num2 + " is Greater");
		System.out.println(result);
	}
}