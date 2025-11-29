package com.codegnan.abstactClass;

import java.util.Scanner;

public class Calculator {
	    final int FACTOR = 2;   // final variable
	    // final method
	    final int getResult(int number, int code) {
	        if (code == 1)
	            return number * FACTOR;     // Multiply
	        else if (code == 2)
	            return number / FACTOR;     // Integer division
	        else
	            return -1; // invalid code
	    }
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        int number = sc.nextInt();
	        int operationCode = sc.nextInt();

	        Calculator calc = new Calculator();

	        System.out.println(calc.getResult(number, operationCode));
	        sc.close();
	    }
	}



