package DAO;

import java.security.PublicKey;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import Entities.Notes;
import Entities.Student;
import util.Hibernateutil;



public class NotesDAO {
	public void savenotes(Notes n) {
		Session session = Hibernateutil.getSessionFactory().openSession();
		
		Transaction tx = session.beginTransaction();
		
		session.save(n);
		tx.commit();
		
		session.close();
	}
	
	
	public Notes getNotes(int id) {
		Session session = Hibernateutil.getSessionFactory().openSession();
		
		
		Notes notes = session.get(Notes.class, id);
		
		session.close();
		return notes;
		
		
	}

	public void updateNotes(Notes notes) {
		Session session = Hibernateutil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		session.merge(notes);
		tx.commit();
		session.close();

	}


	public void deleteNotes(int id) {

	    Session session = Hibernateutil.getSessionFactory().openSession();
	    Transaction tx = session.beginTransaction();

	    Notes notes = session.get(Notes.class, id);

	    if(notes != null){
	        session.remove(notes);
	    }

	    tx.commit();
	    session.close();
	    
	    
	    // only uploader can delete the notes
//	    if(note.getStudent().getStudentId() != loggedInUserId){
//	        System.out.println("You cannot delete this note");
//	    }
	}
	
	public List<Notes> getNotesByStudent(int studentId) {

	    Session session = Hibernateutil
	            .getSessionFactory()
	            .openSession();

	    String hql = "FROM Notes WHERE student.studentId = :studentId";

	    Query<Notes> query = session.createQuery(hql, Notes.class);
	    query.setParameter("studentId", studentId);

	    List<Notes> notes = query.list();

	    session.close();

	    return notes;
	}
	
	
	public List<Notes> getallnotes(){

	    Session session = Hibernateutil
	            .getSessionFactory()
	            .openSession();

	    String hql = "FROM Notes n ORDER BY n.id DESC";
	    Query<Notes>query = session.createQuery(hql, Notes.class);
	    List<Notes> notes = query.list();
	    session.close();
	    return notes;
	}
	
	
	public List<Notes> getbyname(String name){
	    Session session = Hibernateutil
	            .getSessionFactory()
	            .openSession();

	    String hql = "FROM Notes n WHERE n.title LIKE :title";
	    Query<Notes>query = session.createQuery(hql, Notes.class);
	    query.setParameter("title", "%" + name + "%");
	    List<Notes> notes = query.list();
	    session.close();
	    return notes;
	}
	
	
	public List<Notes> getAllNotesWithComments(){

	    Session session = Hibernateutil.getSessionFactory().openSession();

	    String hql = "SELECT DISTINCT n FROM Notes n LEFT JOIN FETCH n.comments";

	    Query<Notes> query = session.createQuery(hql, Notes.class);

	    List<Notes> notes = query.getResultList();

	    session.close();

	    return notes;
	}

}
