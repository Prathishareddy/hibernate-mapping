package engine.java;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainClass {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Car.class);
        cfg.addAnnotatedClass(Engine.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Create Engine
        Engine engine = new Engine();
        engine.setType("Petrol");

        // Create Car
        Car car = new Car();
        car.setBrand("BMW");
        car.setEngine(engine);

        session.persist(engine);
        session.persist(car);

        tx.commit();
        session.close();
        factory.close();
        
        
        System.out.println( car.getEngine().getType());
        
    }
}