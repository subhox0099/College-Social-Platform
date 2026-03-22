package DAO;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.sun.tools.javac.parser.Tokens.Comment;

import Entities.Comments;
import Entities.Notes;
import util.Hibernateutil;

public class CommentDAO {
public void saveComment(Comments c) {
	Session session = Hibernateutil.getSessionFactory().openSession();
	Transaction tx = session.beginTransaction();
	
	session.persist(c);
	tx.commit();
	session.close();
}

public Comments getcomment(int id) {
	Session session = Hibernateutil.getSessionFactory().openSession();
	
	Comments comment = session.get(Comments.class, id); 
	session.close();
	return comment;

}




public void deleteComment(int id) {
	Session session = Hibernateutil.getSessionFactory().openSession();
	Transaction tx = session.beginTransaction();
	Comments comment = session.get(Comments.class, id); 
	session.remove(comment);
	tx.commit();
	session.close();
}


public List<Comments> getcommentbynoteid(int noteId){
	Session session = Hibernateutil.getSessionFactory().openSession();
	String hql = "FROM Comments c WHERE c.note.id = :noteId";
	
	Query<Comments> query = session.createQuery(hql, Comments.class);
	query.setParameter("noteId", noteId);
	
	
	List<Comments> comments = query.getResultList();
	session.close();
	return comments;
	
}



}
