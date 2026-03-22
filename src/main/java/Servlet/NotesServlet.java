package Servlet;

import java.io.IOException;
import java.util.List;

import Entities.Notes;
import Entities.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import servicesDAO.NotesService;

@WebServlet("/notes")
public class NotesServlet extends HttpServlet {

    NotesService notesService = new NotesService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        HttpSession session = request.getSession();
        Student user = (Student) session.getAttribute("user");

        if (user == null) {
            response.getWriter().println("Please login first");
            return;
        }

        // 🔹 Upload Notes
        if ("upload".equals(action)) {

            String title = request.getParameter("title");
            String subject = request.getParameter("subject");
            String url = request.getParameter("url");

            Notes note = new Notes();
            note.setTitle(title);
            note.setSubject(subject);
            note.setNotesUrl(url);

            notesService.saveNotes(user, note);

            response.getWriter().println("Notes uploaded successfully");
        }

        // 🔹 Delete Notes
        else if ("delete".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));

            notesService.deleteNotes(id);

            response.getWriter().println("Notes deleted successfully");
        }

        // 🔹 Update Notes
        else if ("update".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));
            String title = request.getParameter("title");
            String subject = request.getParameter("subject");
            String url = request.getParameter("url");

            Notes note = new Notes();
            note.setNotes_id(id);
            note.setTitle(title);
            note.setSubject(subject);
            note.setNotesUrl(url);

            notesService.updateNotes(note);

            response.getWriter().println("Notes updated successfully");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // 🔹 Get all notes
        if ("all".equals(action)) {

            List<Notes> notes = notesService.getAllNotes();

            for (Notes n : notes) {
                response.getWriter().println(
                        n.getNotes_id() + " | " +
                        n.getTitle() + " | " +
                        n.getSubject() + " | " +
                        n.getNotesUrl()
                );
            }
        }

        // 🔹 Get note by ID
        else if ("get".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));

            Notes n = notesService.getNotesById(id);

            if (n != null) {
                response.getWriter().println("Title: " + n.getTitle());
                response.getWriter().println("Subject: " + n.getSubject());
                response.getWriter().println("URL: " + n.getNotesUrl());
            }
        }

        // 🔹 Get my notes
        else if ("my".equals(action)) {

            int studentId = Integer.parseInt(request.getParameter("studentId"));

            List<Notes> notes = notesService.getMyNotes(studentId);

            for (Notes n : notes) {
                response.getWriter().println(
                        n.getNotes_id() + " | " +
                        n.getTitle() + " | " +
                        n.getSubject()
                );
            }
        }
    }
}