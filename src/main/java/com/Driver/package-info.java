package com.Driver;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.security.auth.Subject;

import com.Entity.Actors;
import com.Entity.Movies;
import com.Entity.Studentss;
import com.Entity.Subjects;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToManyTManyDriver{
	public static void main(String[] args) {
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("prathisha");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
//		Subjects sub1=new Subjects();
//		sub1.setId(101);
//		sub1.setName("Java");
//		sub1.setDays(100);
//		
//		Subjects sub2=new Subjects();
//		sub2.setId(101);
//		sub2.setName("Java");
//		sub2.setDays(100);
//		
//		List<Subjects> list=new ArrayList<Subjects>();
//		list.add(sub1);
//		list.add(sub2);
//		
//		Studentss st=new Studentss();
//		st.setId(1);
//		st.setName("siri");
//		st.setAge(21);
//		st.setSubject(list);
//		
//		
//		transaction.begin();
//		manager.persist(sub1);
//		manager.persist(sub2);
//		manager.persist(st);
//		transaction.commit();
//		
		
		//add the sub existing subject
//		Studentss st=new Studentss();
//		st.setId(2);
//		st.setName("Sihi");
//		st.setAge(21);
//		
//		
//		
//		List<Subjects>subs=new ArrayList<Subjects>();
//		Subjects sub1=new Subjects();
//		
//		Subjects sub2=manager.find(Subjects.class, 101);
//		Subjects sub3=manager.find(Subjects.class, 102);
//		if(sub2!=null && sub3!=null)
//		{
//			subs.add(sub1);
//			subs.add(sub2);
//			subs.add(sub3);
//			st.setSubject(subs);
//			manager.persist(sub1);
//			manager.persist(sub1);
//			transaction.commit();
//			
//			
//		}
//		
		
		
		//updating student
		
		
		
//		transaction.begin();
//		Studentss st=manager.find(Studentss.class,1);
//		if(st!=null) {
//			st.setName("Pramodini Shetty");
//			manager.merge(st);
//			transaction.commit();
//		}
		
		//updating Subject
		
//		transaction.begin();
//		Subjects sub=manager.find(Subjects.class, 101);
//		if(sub!=null) {
//			sub.setDays(100);
//			manager.merge(sub);
//			transaction.commit();
//		}
		
		
		//deleting subject //not recommended way
		transaction.begin();
		Subjects sub=manager.find(Subjects.class, 101);
		Studentss st=manager.find(Studentss.class, 1);
		if(sub!=null && st.getSubject()!=null) {
			st.getSubject().remove(sub);
			manager.remove(sub);
			transaction.commit();
		      
		
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		Actors actors1=new Actors();
//		actors1.setId(1);
//		actors1.setName("Puneeth");
//		actors1.setPrice(99000000);
//		
//		
//		Actors actors2=new Actors();
//		actors2.setId(2);
//		actors2.setName("Radhika");
//	actors2.setPrice(88000);
//	
//	List<Actors>list=new ArrayList<Actors>();
//	list.add(actors1);
//	list.add(actors2);
//	
//	Movies m=new Movies();
//	m.setId(101);
//	m.setMname("Hudugaru");
//	m.setActors(list);
//	
//	
//	transaction.begin();
//	manager.persist(actors1);
//	manager.persist(actors2);
//	manager.persist(m);
//	transaction.commit();
	
	
		
	//fetch existing data
		
		
		

		
		
		
	
	
	 
	 
	}

}