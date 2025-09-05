package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Register {
	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/productdb";
		String user="root";
		String pass="admin";
		try {
			Connection con=DriverManager.getConnection(url, user, pass);
			System.out.println("*** Welcome to Smart Bazaar ***");
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter username :");
			String username=sc.nextLine();
			System.out.println("Enter password :");
			String password=sc.nextLine();
			String q="insert into register(username,password) values(?,?)";
			PreparedStatement pst=con.prepareStatement(q);
			pst.setString(1,username);
			pst.setString(2,password);
			int r=pst.executeUpdate();
			if(r>=1)
			{
				System.out.println("Registered");
			}
			else
			{
				System.out.println("Not Added");
			}
			con.close();
			sc.close();
		} catch (SQLException e) {
		
			e.printStackTrace();
		}
	}

}
