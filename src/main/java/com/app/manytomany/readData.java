package com.app.manytomany;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.utils.Hibernetutils;

public class readData {
	
	public static void main(String[] args) {
		
		SessionFactory sessionFactory = Hibernetutils.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		cart c1 = session.get(cart.class, 2);
		System.out.println(c1.getVersion()+""+c1.getProduct());
		
		product p1 = session.get(product.class, 4);
		System.out.println(p1.getName()+""+p1.getCart());
		
	}

}
