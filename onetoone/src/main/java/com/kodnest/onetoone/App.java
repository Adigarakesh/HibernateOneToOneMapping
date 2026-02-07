package com.kodnest.onetoone;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the srteet no, name  ,city,state,country");
        Adress ad = new Adress(sc.nextInt(), sc.next(), sc.next(), sc.next(), sc.next());
        
        System.out.println("Enter the sname,smarks,sage");
        Student st = new Student(sc.next(), sc.nextInt(), sc.nextInt(), ad);
        
       SessionFactory factory = new  Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
       Session session = factory.openSession();
       
       Transaction trans = session.beginTransaction();
       
       session.persist(st);
       trans.commit();
       
       session.close();
       factory.close();
    }
}
