package servicesDAO;

import java.time.LocalDateTime;
import java.util.List;



import DAO.NotesDAO;
import Entities.Notes;
import Entities.Student;

public class NotesService {
	



	    NotesDAO notesDAO = new NotesDAO();

	    public void saveNotes(Student loggedinStudent, Notes n){
n.setStudent(loggedinStudent);
	         n.setUploaDateTime(LocalDateTime.now());
	        notesDAO.savenotes(n);
	    }


	    public void deleteNotes(int id){

	        Notes notes = notesDAO.getNotes(id);

	        if(notes == null){
	            System.out.println("No such notes!");
	            return;
	        }

	        notesDAO.deleteNotes(id);
	    }


	    public List<Notes> getAllNotesWithComments(){

	        List<Notes> notes = notesDAO.getAllNotesWithComments();

	        if(notes.isEmpty()){
	            System.out.println("No notes found");
	        }

	        return notes;
	    }


	    public void updateNotes(Notes n){

	        Notes existing = notesDAO.getNotes(n.getNotes_id());

	        if(existing == null){
	            System.out.println("No such notes found");
	            return;
	        }

	        notesDAO.updateNotes(n);
	    }


	    public List<Notes> getNotesByName(String name){

	        List<Notes> notes = notesDAO.getbyname(name);

	        if(notes.isEmpty()){
	            System.out.println("No such notes found");
	        }

	        return notes;
	    }


	    public List<Notes> getAllNotes(){

	        List<Notes> notes = notesDAO.getallnotes();

	        if(notes.isEmpty()){
	            System.out.println("No notes found");
	        }

	        return notes;
	    }


	    public List<Notes> getMyNotes(int studentId){

	        List<Notes> notes = notesDAO.getNotesByStudent(studentId);

	        if(notes.isEmpty()){
	            System.out.println("No notes uploaded by the user");
	        }

	        return notes;
	    }


	    public Notes getNotesById(int id){

	        Notes notes = notesDAO.getNotes(id);

	        if(notes == null){
	            System.out.println("Please enter a valid ID");
	        }

	        return notes;
	    }


}