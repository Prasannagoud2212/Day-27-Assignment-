package com.codegnan.abstactClass;

import java.util.Scanner;

public class FlowerMain {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        String type = sc.nextLine();

	        Flower flower;

	        if (type.equals("Rose")) {
	            flower = new Rose();
	        } else {
	            flower = new Lilly();
	        }

	        System.out.println(flower.getType());
	        sc.close();

}
}
