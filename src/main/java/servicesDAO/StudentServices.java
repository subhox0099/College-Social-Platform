package servicesDAO;

import java.util.List;

import org.hibernate.Session;

import DAO.StudentDAO;
import Entities.Student;

public class StudentServices {
	
	
	StudentDAO studentDAO = new StudentDAO();
	
public boolean createAccount(Student student) {
	
	
	Student s = studentDAO.FindByEmail(student.getEmail());
	if(s != null) {
		System.out.println("account already exists!");
		return false;
	}
	studentDAO.saveuser(student);
	return true;
}


public Student login(String email, String pass) {
	Student student = studentDAO.FindByEmail(email);
	
	if(student == null) {
		System.out.println("no user found!");
		return null;
	}
	
	if(!student.verifyPassword(pass)) {
		System.out.println("pasword is invalid");
		return null;
	}
	
	System.out.println("login successfull");
	return student;
	
}


//get student by id

public Student getStudentById(int id) {
	Student student = studentDAO.getStudent(id);
	
	if(student == null) {
		System.out.println("so such student found!!");
		return null;
	}
	
	return student;
	
}

//delete student
//impolement that after entering the password only you will be procedded to delete an account
public void deleteStudent(String email,String password){

	Student student = studentDAO.FindByEmail(email);

	if(student == null){
		System.out.println("No user with this email");
		return;
	}

	if(!student.verifyPassword(password)){
		System.out.println("Invalid password");
		return;
	}

	studentDAO.deleteStudent(student.getStudentId());

	System.out.println("Account deleted successfully");
} 

//update student 

public void updateStudent(Student student) {
	Student existing = studentDAO.FindByEmail(student.getEmail());

	if(existing == null){
		System.out.println("enter a valid user with valid details");
		return;
	}

	studentDAO.updateStudent(student);
}

// get all students


public List<Student> getallStudents(){
	if(studentDAO.getAllStudents() == null) {
		System.out.println("no students exists");
		return null;
	}
	return studentDAO.getAllStudents();
	
}











}
