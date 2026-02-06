package com.hql.HqlManagementSystem.entity;

import javax.persistence.*;

@Entity
@Table(name="products")
public class Product {

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int  pId;
	
	private String pName;
	
	private int qty;
	
	private int prise;

	public int getpId() {
		return pId;
	}

	public void setpId(int pId) {
		this.pId = pId;
	}

	public String getpName() {
		return pName;
	}

	public void setpName(String pName) {
		this.pName = pName;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public int getPrise() {
		return prise;
	}

	public void setPrise(int prise) {
		this.prise = prise;
	}

	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Product(String pName, int qty, int prise) {
		super();
		this.pName = pName;
		this.qty = qty;
		this.prise = prise;
	}
	
	
}
