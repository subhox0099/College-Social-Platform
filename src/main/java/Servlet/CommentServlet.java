package Servlet;

import java.io.IOException;
import java.util.List;

import Entities.Comments;
import Entities.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import servicesDAO.CommentService;

@WebServlet("/comments")
public class CommentServlet extends HttpServlet {

    CommentService commentService = new CommentService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        HttpSession session = request.getSession();
        Student user = (Student) session.getAttribute("user");

        if (user == null) {
            response.getWriter().println("Please login first");
            return;
        }

        // 🔹 ADD COMMENT
        if ("add".equals(action)) {

            int noteId = Integer.parseInt(request.getParameter("noteId"));
            String text = request.getParameter("text");

            Comments comment = new Comments();
            comment.setText(text);

            commentService.addComment(user, noteId, comment);

            response.getWriter().println("Comment added successfully");
        }

        // 🔹 DELETE COMMENT
        else if ("delete".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));

            commentService.deleteComments(id);

            response.getWriter().println("Comment deleted successfully");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int noteId = Integer.parseInt(request.getParameter("noteId"));

        List<Comments> comments = commentService.getAllCommentsOfNotes(noteId);

        if (comments != null) {

            for (Comments c : comments) {

                response.getWriter().println(
                        "Comment ID: " + c.getId() +
                        " | Text: " + c.getText() +
                        " | Student: " + c.getStudent().getName()
                );
            }
        }
    }
}