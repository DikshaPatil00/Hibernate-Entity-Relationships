package com.app.onetomany;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.utils.Hibernetutils;

public class ReadData {

	public static void main(String[] args) {
		
		SessionFactory sessionFactory = Hibernetutils.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
		framework framework = session.get(framework.class,4);
		System.out.println(framework.getFname()+""+framework.getLanguage().getLangname());

		language language = session.get(language.class,1);
		System.out.println(language.getLangname()+""+language.getFrameworks());
		
	}

}
