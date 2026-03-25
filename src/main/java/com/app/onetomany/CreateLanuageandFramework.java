package com.app.onetomany;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.utils.Hibernetutils;

public class CreateLanuageandFramework {

	public static void main(String[] args) {
		
		SessionFactory sessionFactory = Hibernetutils.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
		language one = new language();
		one.setLangname("java");
		
		language two = new language();
		two.setLangname("python");
		
		language four = new language();
		four.setLangname("html");
		
		framework f1 = new framework();
		f1.setFname("spring");
		
		framework f2 = new framework();
		f2.setFname("springboot");
		
		framework f3 = new framework();
		f3.setFname("hybernet");
		
		framework f4 = new framework();
		f4.setFname("django");
		
		framework f5 = new framework();
		f5.setFname("flask");
		
		f1.setLanguage(one);
		f2.setLanguage(one);
		f3.setLanguage(one);
		f4.setLanguage(two);
		f5.setLanguage(two);
		
		List<framework> list1=new ArrayList<framework>();
		list1.add(f1);
		list1.add(f2);
		list1.add(f3);
		
		List<framework> list2=new ArrayList<framework>();
		list2.add(f4);
		list2.add(f5);
		
		one.setFrameworks(list1);
		two.setFrameworks(list2);
		
		
		session.save(one);
		session.save(two);
		session.save(four);
		
		session.save(f1);
		session.save(f2);
		session.save(f3);
		session.save(f4);
		session.save(f5);
		
		
		transaction.commit();
	}
}
