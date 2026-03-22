package Servlet;

import java.io.IOException;
import java.util.List;

import Entities.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import servicesDAO.StudentServices;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {

    StudentServices studentService = new StudentServices();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // 🔹 SIGNUP
        if ("signup".equals(action)) {

            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String department = request.getParameter("department");
            int semester = Integer.parseInt(request.getParameter("semester"));

            Student student = new Student();
            student.setName(name);
            student.setEmail(email);
            student.setPassword(password);
            student.setDepartment(department);
            student.setSemester(semester);

            boolean created = studentService.createAccount(student);

            if (created) {
                response.getWriter().println("Account created successfully");
            } else {
                response.getWriter().println("Account already exists");
            }
        }

        // 🔹 LOGIN
        else if ("login".equals(action)) {

            String email = request.getParameter("email");
            String password = request.getParameter("password");

            Student student = studentService.login(email, password);

            if (student != null) {

                HttpSession session = request.getSession();
                session.setAttribute("user", student);

                response.getWriter().println("Login successful");

            } else {
                response.getWriter().println("Invalid email or password");
            }
        }

        // 🔹 DELETE ACCOUNT
        else if ("delete".equals(action)) {

            String email = request.getParameter("email");
            String password = request.getParameter("password");

            studentService.deleteStudent(email, password);

            response.getWriter().println("Delete request processed");
        }

        // 🔹 UPDATE STUDENT
        else if ("update".equals(action)) {

            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String department = request.getParameter("department");
            int semester = Integer.parseInt(request.getParameter("semester"));

            Student student = new Student();
            student.setName(name);
            student.setEmail(email);
            student.setDepartment(department);
            student.setSemester(semester);

            studentService.updateStudent(student);

            response.getWriter().println("Student updated successfully");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // 🔹 GET STUDENT BY ID
        if ("get".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));

            Student student = studentService.getStudentById(id);

            if (student != null) {

                response.getWriter().println(
                        student.getStudentId() + " | " +
                        student.getName() + " | " +
                        student.getEmail() + " | " +
                        student.getDepartment() + " | " +
                        student.getSemester()
                );
            }
        }

        // 🔹 GET ALL STUDENTS
        else if ("all".equals(action)) {

            List<Student> students = studentService.getallStudents();

            for (Student s : students) {

                response.getWriter().println(
                        s.getStudentId() + " | " +
                        s.getName() + " | " +
                        s.getEmail() + " | " +
                        s.getDepartment() + " | " +
                        s.getSemester()
                );
            }
        }
    }
}