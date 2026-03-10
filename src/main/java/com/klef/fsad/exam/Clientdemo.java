package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class Clientdemo
{
 public static void main(String[] args)
 {

  Configuration cfg = new Configuration();
  cfg.configure("hibernate.cfg.xml");

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  Department d = new Department();
  d.setName("CSE");
  d.setDescription("Computer Science Department");
  d.setDate(new Date());
  d.setStatus("Active");

  session.save(d);

  tx.commit();

  System.out.println("Record Inserted");

  Transaction tx2 = session.beginTransaction();

  Department dep = session.get(Department.class,1);

  if(dep!=null)
  {
   session.delete(dep);
   System.out.println("Record Deleted");
  }

  tx2.commit();

  session.close();
  sf.close();

 }
}