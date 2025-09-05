package com;

import java.sql.SQLException;
import java.util.Scanner;

public class MainCode {
	public static void main(String[] args) throws SQLException {
		Scanner sc = new Scanner(System.in);
		Logics l = new Logics();
		System.out.println("Enter Username");
		String un = sc.nextLine();
		System.out.println("Enter Password");
		String up = sc.nextLine();
		boolean r = l.login(un, up);
		if (r == true) {
			System.out.println("*** Welcome to Smart Bazaar ***");
			System.out.println("Welcome User..!");
			while (true) {
				System.out.println("Choose Any: \n 1-ADD \n 2-VIEW \n 3-DELETE \n 4-UPDATE \n 5.EXIT");
				int opt = sc.nextInt();
				if (opt == 1) {
					System.out.print("Enter Product Name: ");
					sc.nextLine();
					String pn = sc.nextLine();
					System.out.print("Enter Category: ");
					String cat = sc.nextLine();
					System.out.print("Enter Quantity: ");
					int qu = sc.nextInt();
					System.out.print("Enter Price: ");
					double pr = sc.nextDouble();
					l.add(pn, cat, qu, pr);
				} else if (opt == 2) {
					l.view();
				} else if (opt == 3) {
					System.out.print("Enter Product ID whose record to be removed: ");
					int pid = sc.nextInt();
					System.out.print("Also Enter Product Name: ");
					sc.nextLine();
					String pn = sc.nextLine();

					System.out.println("Do you confirm to delete this product? Yes/No: ");
					char conf = sc.next().charAt(0);
					if (conf == 'Y' || conf == 'y') {
						l.delete(pid, pn);
					} else {
						System.out.println("Try Again..!");
					}
				} else if (opt == 4) {
					System.out.print("Enter Product ID whose price to be updated: ");
					int pid = sc.nextInt();
					System.out.print("Also Enter Product Name: ");
					sc.nextLine();
					String pn = sc.nextLine();
					System.out.print("Enter Updated Product Price: ");
					double price = sc.nextDouble();
					l.update(pid, pn, price);
				} else if (opt == 5) {
					System.out.println("Thank you for shopping...!");
					break;
				} else {
					System.out.println("Invalid Option");
				}
			}
		} else {
			System.out.println("Login failed !!!");
		}
		sc.close();
	}

}
