package com.web;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.entity.Cart;
import com.entity.User;
import com.utils.Hibernetutils;

public class ReadData {

	public static void main(String[] args) {
		
		SessionFactory sessionFactory = Hibernetutils.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		//User user = session.get(User.class,1);
		//System.out.println( user.getUserID()+""+user.getUsername());
		
		Cart cart = session.get(Cart.class,3);
		System.out.println(cart.getVersion()+""+cart.getUser().getUsername());
	}
}
