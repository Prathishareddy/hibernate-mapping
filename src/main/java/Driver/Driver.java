package Driver;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Transaction;

import Entity.Accounts;
import Entity.Bank;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver {
	public static void main(String[] args) {
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pramodini");
		EntityManager manager=factory.createEntityManager();
		 EntityTransaction transaction=manager.getTransaction();
		 
//		 Accounts acc1=new Accounts();
//		 acc1.setAid(101);
//		 acc1.setName("sihi");
//		 acc1.setBal(100000000);
//		 
//		 Accounts acc2=new Accounts();
//		 acc2.setAid(102);
//		 acc2.setName("pavi");
//		 acc2.setBal(100000000);
//		 
//		 
//		 Accounts acc3=new Accounts();
//		 acc3.setAid(103);
//		 acc3.setName("poorvi");
//		 acc3.setBal(100000000);
//		 
//		 Accounts acc4=new Accounts();
//		 acc4.setAid(104);
//		 acc4.setName("kala");
//		 acc4.setBal(100000000);
//		 
//		 Accounts acc5=new Accounts();
//		 acc5.setAid(105);
//		 acc5.setName("Rahul");
//		 acc5.setBal(100000000);
//		 
//		 
//		 Accounts acc6=new Accounts();
//		 acc6.setAid(106);
//		 acc6.setName("Pallavi");
//		 acc6.setBal(100000000);
//		 
//		 List<Accounts>list=new ArrayList<Accounts>();
//		 list.add(acc1);
//		 list.add(acc2);
//		 list.add(acc3);
//		 
//		 List<Accounts>list1=new ArrayList<Accounts>();
//		 list1.add(acc3);
//		 list1.add(acc4);
//		 list1.add(acc6);
//		 
//	    Bank bank=new Bank();
//	   bank.setId(1);
//	   bank.setName("SBI");
//	   bank.setAccount(list);
//		    
//		    Bank bank2=new Bank();
//		    bank2.setId(2);
//		    bank2.setName("Axis");
//		    bank.setAccount(list1);
//		    
//		    transaction.begin();
//		    manager.persist(bank);
//		    manager.persist(bank2);
//		    transaction.commit();
//		 
//	}
//}
		 
		 
//		Bank bank= manager.find(Bank.class, 1);
//		if(bank!=null&&bank.getAccount()!=null) {
//			for(Accounts accounts:bank.getAccount()) {
//	    		System.out.println(bank.getName()+"has"+accounts.getName());
//	    	}
//	    }
//		
//		 Accounts acc=manager.find(Accounts.class, 102);
//		    if(acc!=null) {
//		    	System.out.println(acc.getName()+" "+acc.getBal());
//		    }
		 
		 
		 
		 
		 
		 
		 transaction.begin();
		 Accounts toUpdate=null;
		 Bank b1=manager.find(Bank.class, 1);
		 Accounts a1=manager.find(Accounts.class, 103);
		 if(b1!=null && a1!=null) {
			for(Accounts acc :b1.getAccount()) {
				toUpdate=acc;
			}
			
		 }
		 toUpdate.setBal(999000);
		 manager.merge(toUpdate);
		 transaction.commit();
		}
		 

}
	


















//package hiberdemo.demo;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import hibernetdemo.entity.Accounts;
//import hibernetdemo.entity.Bank;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.EntityManagerFactory;
//import jakarta.persistence.EntityTransaction;
//import jakarta.persistence.Persistence;
//
//public class Driver3 {
//
//	public static void main(String[] args) {
//		EntityManagerFactory factory =
//	            Persistence.createEntityManagerFactory("Nishu");
//
//	    EntityManager manager = factory.createEntityManager();
//
//	    EntityTransaction transaction=manager.getTransaction();
//	    
//	    Accounts ac1=new Accounts();
//	    ac1.setId(101);
//	    ac1.setName("Nishu");
//	    ac1.setBalance(100000);
//	    
//	    Accounts ac2=new Accounts();
//	    ac2.setId(102);
//	    ac2.setName("Nithi");
//	    ac2.setBalance(800000);
//	    
//	    Accounts ac3=new Accounts();
//	    ac3.setId(103);
//	    ac3.setName("Nithi");
//	    ac3.setBalance(800000);
//	    
//	    
//	    List<Accounts>list=new ArrayList<Accounts>();
//	    list.add(ac1);
//	    list.add(ac2);
	    
//	    List<Accounts>list1=new ArrayList<Accounts>();
//	    list1.add(ac3);
	    
//	    Bank bank=new Bank();
//	    bank.setId(1);
//	    bank.setName("SBI");
//	    bank.setAccounts(list);
	    
//	    Bank bank2=new Bank();
//	    bank2.setId(2);
//	    bank2.setName("Axis");
//	    bank2.setAccounts(list1);
	    
//	    transction.begin();
//	    manager.persist(bank);
	  //  manager.persist(bank2);
//	    transaction.commit();
//	    
//	    Bank bank =manager.find(Bank.class, 1);
//	    if(bank!=null && bank.getAccounts()!=null)
//	    {
//	    	for(Accounts accounts:bank.getAccounts()) {
//	    		System.out.println(bank.getName()+"has"+accounts.getName());
//	    	}
//	    }
//	    Accounts acc=manager.find(Accounts.class, 102);
//	    if(acc!=null) {
//	    	System.out.println(acc.getName()+" "+acc.getBalance());
//	    }
//	    
//           
