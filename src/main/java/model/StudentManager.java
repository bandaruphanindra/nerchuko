
package model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class StudentManager {
 public String addStudent(Student S) throws Exception
 {
  SessionFactory SF = new Configuration().configure().buildSessionFactory();
  Session SES = SF.openSession();
  
  SES.getTransaction().begin();
  SES.persist(S);
  SES.getTransaction().commit();
  
  SES.close();
  SF.close();
  
  return "Data saved successfully!";
 }
}
