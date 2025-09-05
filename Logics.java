package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Logics {
	String url = "jdbc:mysql://localhost:3306/productdb";
	String user = "root";
	String pass = "admin";

	Connection con;

	public Logics() throws SQLException {
		con = DriverManager.getConnection(url, user, pass);
	}

	public boolean login(String user, String pass) throws SQLException {
		boolean res = false;
		String q = "select * from register where username=? and password=?";
		PreparedStatement pst = con.prepareStatement(q);
		pst.setString(1, user);
		pst.setString(2, pass);
		ResultSet rs = pst.executeQuery();
		while (rs.next()) {
			res = true;
		}
		return res;
	}

	public void add(String pname, String category, int qty, double price) throws SQLException {
		String q = "insert into product(pname,category,qty,price)values(?,?,?,?)";
		PreparedStatement pst = con.prepareStatement(q);
		pst.setString(1, pname);
		pst.setString(2, category);
		pst.setInt(3, qty);
		pst.setDouble(4, price);
		int res = pst.executeUpdate();
		System.out.println(res >= 1 ? "Added" : "Not Added");
	}

	public void view() throws SQLException {
		String q = "select *from product";
		PreparedStatement pst = con.prepareStatement(q);
		ResultSet rs = pst.executeQuery();
		System.out.println("-----------------------------------------");
		System.out.println("ID \t Name \t Category \t Quan \t Price");
		while (rs.next()) {
			System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getString(3) + "\t" + rs.getInt(4)
					+ "\t" + rs.getDouble(5));
		}
		System.out.println("-----------------------------------------");
	}

	public void update(int pid, String pname, double price) throws SQLException {
		String q = "update product set price=? where pid=? and pname=?";
		PreparedStatement pst = con.prepareStatement(q);
		pst.setDouble(1, price);
		pst.setInt(2, pid);
		pst.setString(3, pname);
		int res = pst.executeUpdate();
		System.out.println(res >= 1 ? "Price Updated" : "Not Updated");
	}

	public void delete(int pid, String pname) throws SQLException {
		String q = "delete from product where pid=? and pname=?";
		PreparedStatement pst = con.prepareStatement(q);
		pst.setInt(1, pid);
		pst.setString(2, pname);
		int res = pst.executeUpdate();
		System.out.println(res >= 1 ? "Product Removed" : "Not Removed");
	}

}
