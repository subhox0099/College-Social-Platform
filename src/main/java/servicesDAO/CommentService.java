package servicesDAO;

import java.util.List;

import DAO.CommentDAO;
import DAO.NotesDAO;
import Entities.Comments;
import Entities.Notes;
import Entities.Student;

public class CommentService {
	CommentDAO commentDAO = new CommentDAO();
	NotesDAO NotesDAO = new NotesDAO();
	//add comments
	public void addComment(Student loggedinUser,int noteId, Comments c ) {
		Notes notes = NotesDAO.getNotes(noteId);
		
		if(notes == null) {
			System.out.println("no such notes found to comment");
			return;
		}
		
		c.setStudent(loggedinUser);
		c.setNote(notes);
		
		commentDAO.saveComment(c);
	}
	
	
	// delete comments
	
	public void deleteComments(int id) {
		Comments comments = commentDAO.getcomment(id);
		
		if(comments == null) {
			System.out.println("no comments found!!");
			return;
			}
		
		
		commentDAO.deleteComment(id);
		
	}
	
	
	// get all comments by notes id
	
	public List<Comments> getAllCommentsOfNotes(int notesId){
		List<Comments> cms = commentDAO.getcommentbynoteid(notesId);
		
		if(cms == null) {
			System.out.println("this note contains no comments");
			return  null;
		}
		
		return cms;
	}
	
	//
	
	

}
