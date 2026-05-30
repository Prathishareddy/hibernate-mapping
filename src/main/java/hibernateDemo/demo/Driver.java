package hibernateDemo.demo;
package hibernateDemo.demo;

import java.util.List;

import com.Entity.Principal;
import com.Entity.Student;
import com.Entity.Teacher;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Driver {
	public static void main(String[] args) {
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pramodini");
		EntityManager manager=factory.createEntityManager();
//		EntityTransaction transaction=manager.getTransaction();
//		Teacher tech=new Teacher();
//		tech.setId(201);
//		tech.setName("MOUNA");
//		tech.setAge(20);
//		
//		Student stud=new Student();
//		stud.setId(201);
//		stud.setName("Mouna");
//		stud.setAge(20);
//		
//		Principal princy=new Principal();
//		princy.setId(201);
//		princy.setName("mona");
//		princy.setAge(20);
//		
		
		
		
		//update
//		transaction.begin();
//		manager.persist(tech);
//		manager.persist(stud);
//		manager.persist(princy);
//		transaction.commit();
//		transaction.begin();
//		Teacher tech=manager.find(Teacher.class,201);
//			if(tech!=null) {
//				tech.setName("Pramodini Shetty");
//				tech.setAge(20);
//				manager.merge(tech);
//				transaction.commit();
//			}
//			else
//				System.out.println("Invalid id......");
		
		
//		remove
		
//		transaction.begin();
//		Teacher tech=manager.find(Teacher.class, 201);
//		if(tech!=null) {
//			manager.remove(tech);
//			transaction.commit();
//			
//		}
//		else {
//			System.out.println("Invalid id....");
//		}
		
		
		
		
		
//		
//		fetch
		
//		Teacher tech=manager.find(Teacher.class, 105);
//		if(tech!=null) {
//			System.out.println(tech.getName());
//		}
		
//		Query query=manager.createQuery("from Teacher");
		
//	Query query=manager.createQuery("from Teacher where age>=?1");
		
//		Query query=manager.createQuery("from Teacher where age>=:age");	
//	query.setParameter("age", 21);
//		List<Teacher>list=query.getResultList();
//		for(Teacher teacher:list) {
//			System.out.println(teacher.getName()+" "+teacher.getId()+" "+teacher.getAge());
		
		//MAX age
		Query query = manager.createQuery("SELECT MAX(t.age) FROM Teacher t");
		Integer maxAge = (Integer) query.getSingleResult();
		System.out.println(maxAge);
		
		
		//starts with P
		Query q2=manager.createQuery("from Teacher where name LIKE :name");
		q2.setParameter("name", "P%");
		List<Teacher>list=q2.getResultList();
		for(Teacher teacher:list) {
			System.out.println(teacher.getName());
		}
		
		
		//starts with P
				Query q3=manager.createQuery("from Teacher where name LIKE :name");
				q3.setParameter("name", "%i");
				List<Teacher>list3=q3.getResultList();
				for(Teacher teacher:list3) {
					System.out.println(teacher.getName());
				}
   
				//count of max age
				Query q4 = manager.createQuery(
					    "SELECT COUNT(t) FROM Teacher t WHERE t.age = (" +
					    "SELECT MAX(t2.age) FROM Teacher t2)"
					);

					Long count = (Long) q4.getSingleResult();
					System.out.println(count);
					
					//youngest teacher
					Query q5 = manager.createQuery("SELECT t.name FROM Teacher t WHERE t.age = ("+
											    "SELECT MIN(t2.age) FROM Teacher t2)");
					String name = (String) q5.getSingleResult();
					System.out.println(name);

					
					//oder by age desc
					Query q6 = manager.createQuery("FROM Teacher  ORDER BY age DESC");

					List<Teacher> list6 = q6.getResultList();
					for (Teacher teacher : list6) {
					    System.out.println(teacher.getName());
					}
					
					//oder by age ASC
					Query q7 = manager.createQuery("FROM Teacher  ORDER BY age ASC");

					List<Teacher> list7 = q7.getResultList();
					for (Teacher teacher : list7) {
					    System.out.println(teacher.getName());
					}

					
					
					//oder by age ASC
					Query q8= manager.createQuery("FROM Teacher  ORDER BY name ASC");

					List<Teacher> list8 = q8.getResultList();
					for (Teacher teacher : list8) {
					    System.out.println(teacher.getName());
					}
					}
					

		