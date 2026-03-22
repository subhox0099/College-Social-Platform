package Entities;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;



@Entity
public class Comments {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private int id;

	private String text;

	@ManyToOne
	@JoinColumn(name="student_id")

	private Student student;

	@ManyToOne
	@JoinColumn(name="note_id")

	private Notes note;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Notes getNote() {
		return note;
	}

	public void setNote(Notes note) {
		this.note = note;
	}
	


	public Comments(int id, String text, Student student, Notes note) {
		super();
		this.id = id;
		this.text = text;
		this.student = student;
		this.note = note;
	}

	public Comments() {
		// TODO Auto-generated constructor stub
	}
	
	
}
