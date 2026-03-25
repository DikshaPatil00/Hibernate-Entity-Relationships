package com.app.manytomany;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class product {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int pid;
	
	@Column
	private String name;
	
	@ManyToMany
	private List<cart> cart= new ArrayList<cart>();

	public List<cart> getCart() {
		return cart;
	}

	public void setCart(List<cart> cart) {
		this.cart = cart;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "product [pid=" + pid + ", name=" + name + "]";
	}
	
}
