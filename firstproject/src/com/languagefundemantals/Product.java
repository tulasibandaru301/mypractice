package com.languagefundemantals;

import java.util.Scanner;

public class Product {
	private int product_id;
	 private String product_name;
	 private int price;
	 private int stock_quantity;
	 
	  void update_stock(int quantity) {
		  System.out.println(stock_quantity);
		  
	  }
	  void sellproduct(int quantity) {
		  if(stock_quantity>quantity) {
			  stock_quantity-=quantity;
			  update_stock(stock_quantity);
		  }
		  
	  }
	  void getproductDetails() {
		  System.out.println(product_id);
		  System.out.println(product_name);
		  System.out.println(price);
		  System.out.println(stock_quantity);
	  }
	  
	 

	public int getProduct_id() {
		return product_id;
	}
	  public void setProduct_id(int product_id) {
		  this.product_id = product_id;
	  }
	  public String getProduct_name() {
		  return product_name;
	  }
	  public void setProduct_name(String product_name) {
		  this.product_name = product_name;
	  }
	  public int getPrice() {
		  return price;
	  }
	  public void setPrice(int price) {
		  if(price>0) {
		  this.price = price;
		  }
	  }
	  public int getStock_quantity() {
		  return stock_quantity;
	  }
	  public void setStock_quantity(int stock_quantity) {
		  this.stock_quantity = stock_quantity;
	  }
	  
	public static void main(String[] args) {
		Product p1= new Product();
		p1.setProduct_id(101);
		p1.setProduct_name("likitha");
		p1.setStock_quantity(200);
		p1.setPrice(1000);
		p1.getproductDetails();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the quantity");
		int quantity=sc.nextInt();
		p1.sellproduct(quantity);
		
		
		
	}

}
