package schoolDriver;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import schoolEntity.School;
import schoolEntity.Student;

public class SchoolDriver {
	public static void main(String[] args) {
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("prathisha");
		EntityManager manager=factory.createEntityManager();
		 EntityTransaction transaction=manager.getTransaction();
		 
//		 Student st1=new Student();
//		 st1.setId(103);
//		 st1.setName("siri");
//		 st1.setAge(21);
//		 st1.setSub("java");
//		 
//		 Student st2=new Student();
//		 st2.setId(105);
//		 st2.setName("nidhi");
//		 st2.setAge(20);
//		 st2.setSub("python");
//		 
//		 List<Student>list=new ArrayList<Student>();
//		 list.add(st1);
//		 list.add(st2);
//		 
//		 School school=new School();
//		   school.setId(3);
//		   school.setName("Qspider");
//		   school.setStudent(list);
//		   
//		   transaction.begin();
//		   manager.persist(school);
//		   transaction.commit();
		   
		   
		  School school= manager.find(School.class, 1);
			if(school!=null&& school.getStudent()!=null) {
				for(Student student:school.getStudent()) {
		    		System.out.println(student.getName()+"has"+student.getSub());
		    	}
		    }
		   
		 
		
	}

}
