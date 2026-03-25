package com.web;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.entity.User;
import com.utils.Hibernetutils;

public class deleteUser {

	public static void main(String[] args) {
		
		SessionFactory sessionFactory = Hibernetutils.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
		User user = session.get(User.class,1);
		session.delete(user);
		
		transaction.commit();

	}

}
