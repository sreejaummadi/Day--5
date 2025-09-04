package com.codegnan.javafundamentals;
import java.util.Scanner;
public class Increment_Decrement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Character");
		char a = sc.next().charAt(0);
		char prev = --a;
		System.out.println("Print Previous Letter " +prev );
		char current=++a;
		char next = ++current;
		System.out.println("Print Next Letter " + next);
	}
}