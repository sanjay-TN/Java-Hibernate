package com.hibernate.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App 
{
    public static void main( String[] args )
    {
    	Student s1=null;
//    	s1.setId(101);
//    	s1.setName("san");
//    	s1.setStudentClass("dev");
//    	Marks m=new Marks();

//    	s1.setId(103);
//    	s1.setName("latif");
//    	s1.setStudentClass("swe");
    	
    	
//    	s1.setStudent_marks(m);
//    	m.setCompmarks(12.5);
//    	m.setEngmarks(16);
//    	m.setMathmarks(15);
    	
    	
    	StandardServiceRegistry ssr=new StandardServiceRegistryBuilder().configure().build();
    	Metadata meta=new MetadataSources(ssr).getMetadataBuilder().build();
    	SessionFactory sf=meta.getSessionFactoryBuilder().build();
    	Session session=sf.openSession();
    	Transaction t=session.beginTransaction();
    	s1=session.get(Student.class,101);
    	System.out.print(s1);
//    	session.save(s1);
    	t.commit();
//    	System.out.print("data saved successfully");
    	sf.close();
    	session.close();
    	
    }
}
