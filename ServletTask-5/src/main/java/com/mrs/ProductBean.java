package com.mrs;

public class ProductBean {
	
	private int id;
	private String Name;
	private int qty;
	private int price;
	
	public ProductBean() {
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "ProductBean [id=" + id + ", Name=" + Name + ", qty=" + qty + ", price=" + price + "]";
	}
	
	
}
