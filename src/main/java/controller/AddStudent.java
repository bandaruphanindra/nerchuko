package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Student;
import model.StudentManager;

/**
 * Servlet implementation class AddStudent
 */
@WebServlet("/AddStudent")
public class AddStudent extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddStudent() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int sid = 0;
        String sname = request.getParameter("T2");
        String sdept = request.getParameter("T3");

        try {
            sid = Integer.parseInt(request.getParameter("T1"));
        } catch (NumberFormatException e) {
            response.setContentType("text/html");
            PrintWriter pw = response.getWriter();
            pw.println("Invalid student ID format.");
            RequestDispatcher rd = request.getRequestDispatcher("index.html");
            rd.include(request, response);
            return;
        }

        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        try {
            Student student = new Student();
            student.setSid(sid);
            student.setSname(sname);
            student.setSdept(sdept);

            StudentManager studentManager = new StudentManager();
            String ack = studentManager.addStudent(student);
            pw.println(ack);
        } catch (Exception e) {
            pw.println("Error: " + e.getMessage());
        }

        RequestDispatcher rd = request.getRequestDispatcher("index.html");
        rd.include(request, response);
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
