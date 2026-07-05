package com.jsp.Hibernate5M2M;

import java.io.ObjectInputFilter.Config;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
	public static void main( String[] args )
	{
		//        Students s1 = new Students();
		//        s1.setsId(1);
		//        s1.setsName("RudreshS.");
		//        
		//        Students s2 = new Students();
		//        s2.setsId(2);
		//        s2.setsName("Ruhi");
		//        
		//        Subjects sub1 = new Subjects();
		//        sub1.setSubID(001);
		//        sub1.setSubjectName("Maths");
		//        
		//        Subjects sub2 = new Subjects();
		//        sub2.setSubID(002);
		//        sub2.setSubjectName("Astronomy");
		//     
		//        Subjects sub3 = new Subjects();
		//        sub3.setSubID(003);
		//        sub3.setSubjectName("ComputerScience");
		//     
		//        s1.setSubjects(sub1);
		//        s2.setSubjects(sub2);
		//        
		//        sub1.setsList(Arrays.asList(s1,s2));
		//        sub2.setsList(Arrays.asList(s1,s2));


		//        Configuration cfg = new Configuration().configure().addAnnotatedClass(Students.class)
		//        					.addAnnotatedClass(Subjects.class);
		//        SessionFactory sf = cfg.buildSessionFactory();
		//        Session session = sf.openSession();
		//        Transaction t = session.beginTransaction();
		//        
		////        session.save(sub1);
		////        session.save(sub2);
		////        session.save(sub3);
		//        session.save(s1);
		//        session.save(s2);

		Configuration cfg = new Configuration().configure().addAnnotatedClass(Students.class)
				.addAnnotatedClass(Subjects.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction t = session.beginTransaction();

//GET() -> It fatches the data from the database/table and if there is no such data is present
		Students std = session.get(Students.class, 4);
		System.out.println("******************GET METHOD***"+std);
		
//LOAD() -> it returns the brief information about the Exception just like printStackTrace() do.
		Students std2 = session.load(Students.class, 4);
		System.out.println("******************LOAD METHOD***"+std2);


		t.commit();
		session.close();

	}
}
