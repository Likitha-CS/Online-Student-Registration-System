package com.example.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.sql.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String USER = "root"; // Change if needed
    private static final String PASS = "cslikitha"; // Change if needed

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        String password = request.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            String sql = "INSERT INTO students (name, email, course, password) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, course);
            ps.setString(4, password);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                out.println("<html><body>");
                out.println("<h2>Registration Successful!</h2>");
                out.println("<p>Welcome, " + name + "!</p>");
                out.println("<a href='index.html'>Go Back</a>");
                out.println("</body></html>");
            } else {
                out.println("<html><body>");
                out.println("<h2>Registration Failed!</h2>");
                out.println("<a href='index.html'>Try Again</a>");
                out.println("</body></html>");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<html><body>");
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
            out.println("</body></html>");
        }
        System.out.println(name+" " +email+" " +course+" "+password);
    }
}

