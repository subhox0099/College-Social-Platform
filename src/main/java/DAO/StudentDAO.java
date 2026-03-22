package DAO;

import java.security.PublicKey;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import util.Hibernateutil;
import Entities.Student;

public class StudentDAO {
public void saveuser(Student s) {
	Session session = Hibernateutil.getSessionFactory().openSession();
	
	Transaction tx = session.beginTransaction();
	
	session.save(s);
	
	tx.commit();
	session.close();
}

public Student getStudent(int id) {
	Session session = Hibernateutil.getSessionFactory().openSession();
	
	
	Student student = session.get(Student.class, id);
	
	session.close();
	return student;
	
	
}

public void updateStudent(Student student) {
	Session session = Hibernateutil.getSessionFactory().openSession();
	Transaction tx = session.beginTransaction();
	session.merge(student);
	tx.commit();
	session.close();

}


public void deleteStudent(int id) {

	Session session = Hibernateutil.getSessionFactory().openSession();
	Transaction tx = session.beginTransaction();

	Student student = session.get(Student.class, id);

	if(student != null){
		session.remove(student);
	}

	tx.commit();
	session.close();
}
public Student FindByEmail(String email){

	Session session = Hibernateutil.getSessionFactory().openSession();

	String hql = "FROM Student WHERE email = :email";

	Query<Student> query = session.createQuery(hql, Student.class);
	query.setParameter("email", email);

	Student student = query.uniqueResult();

	session.close();

	return student;
}

public List<Student> getAllStudents() {

    Session session = Hibernateutil
            .getSessionFactory()
            .openSession();

    String hql = "FROM Student";

    Query<Student> query = session.createQuery(hql, Student.class);

    List<Student> students = query.list();

    session.close();

    return students;
}
}
