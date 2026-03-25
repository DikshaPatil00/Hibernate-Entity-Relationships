package com.app.manytomany;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.utils.Hibernetutils;

public class createcartandproduct {
	
	public static void main(String[] args) {
		
		SessionFactory sessionFactory = Hibernetutils.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
		cart c1 = new cart();
		c1.setVersion("1.0.1");
		
		cart c2 = new cart();
		c2.setVersion("2.0.2");
		
		cart c3 = new cart();
		c3.setVersion("3.0.3");
		
		product p1 = new product();
		p1.setName("mobile");
		
		product p2 = new product();
		p2.setName("ipad");
		
		product p3 = new product();
		p3.setName("watch");
		
		product p4 = new product();
		p4.setName("pen");
		
		List<product> list1 = new ArrayList<product>();
		list1.add(p1);
		list1.add(p2);
		list1.add(p3);
		
		List<product> list2 = new ArrayList<product>();
		list1.add(p1);
		list1.add(p4);
		list1.add(p2);
		
		List<product> list3 = new ArrayList<product>();
		list1.add(p2);
		list1.add(p4);
				
		c1.setProduct(list1);
		c2.setProduct(list2);
		c3.setProduct(list3);
		
		List<cart> l1 = new ArrayList<cart>();
		l1.add(c1);
		l1.add(c2);
		l1.add(c3);
		
		List<cart> l2 = new ArrayList<cart>();
		l2.add(c1);
		l2.add(c2);
		
		List<cart> l3 = new ArrayList<cart>();
		l3.add(c1);
		
		
		p1.setCart(l1);
		p2.setCart(l2);
		p3.setCart(l3);
		
		session.save(c1);
		session.save(c2);
		session.save(c3);
		
		session.save(p1);
		session.save(p2);
		session.save(p3);
		session.save(p4);
		
		
		transaction.commit();
	}

}
