package com.codegnan.javafundamentals;

import java.util.Scanner;

public class ShoppingBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Bill");
		int bill=sc.nextInt();
		double discount = bill>1000 ? bill*10/100 : 0;
		double finalbill = bill - discount;
		System.out.println("Discount Applied --> " +discount);
		System.out.println("Final bill --> "+finalbill);
		sc.close();

	}

}
