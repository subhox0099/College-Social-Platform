package Entities;

import java.security.PrivateKey;
import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

@Entity
public class Notes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int Notes_id;
private LocalDateTime uploaDateTime;
private String Title;
private String Subject;
private String NotesUrl;
@ManyToOne
private Student student;
@OneToMany
private List<Comments> comments;

public Student getStudent() {
	return student;
}

public void setStudent(Student student) {
	this.student = student;
}


public int getNotes_id() {
	return Notes_id;
}

public void setNotes_id(int notes_id) {
	Notes_id = notes_id;
}

public String getTitle() {
	return Title;
}

public void setTitle(String title) {
	Title = title;
}

public String getSubject() {
	return Subject;
}

public void setSubject(String subject) {
	Subject = subject;
}

public String getNotesUrl() {
	return NotesUrl;
}

public void setNotesUrl(String notesUrl) {
	NotesUrl = notesUrl;
}

public List<Comments> getComments() {
	return comments;
}

public void setComments(List<Comments> comments) {
	this.comments = comments;
}




public LocalDateTime getUploaDateTime() {
	return uploaDateTime;
}


//public Notes(int notes_id, String title, String subject, String notesUrl, List<Comments> comments) {
//	
//	Notes_id = notes_id;
//	Title = title;
//	Subject = subject;
//	NotesUrl = notesUrl;
//	this.comments = comments;
//}

public Notes(int notes_id, String title, String subject, String notesUrl, List<Comments> comments) {
	// TODO Auto-generated constructor stub
	Notes_id = notes_id;
	Title = title;
	Subject = subject;
	NotesUrl = notesUrl;
	this.comments = comments;
}

public Notes() {
	// TODO Auto-generated constructor stub
}

public void setUploaDateTime(LocalDateTime now) {
	// TODO Auto-generated method stub
	this.uploaDateTime = uploaDateTime;
}




}
