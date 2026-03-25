package com.web;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.entity.Cart;
import com.entity.User;
import com.utils.Hibernetutils;

public class CreateCartandUser {

	public static void main(String[] args) {
		
		SessionFactory sessionFactory = Hibernetutils.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
		User user1 = new User();
		user1.setUsername("jay");
		
		User user2 = new User();
		user2.setUsername("pavan");
		
		Cart cart1 = new Cart();
		cart1.setVersion("1.0.1");
		
		Cart cart2 = new Cart();
		cart2.setVersion("1.0.2");
		
		user1.setCart(cart1);
		user2.setCart(cart2);
		
		cart1.setUser(user1);
		cart2.setUser(user2);
		
		session.save(user1);
		session.save(user2);
		session.save(cart1);
		session.save(cart2);
		
		transaction.commit();
	}
}
