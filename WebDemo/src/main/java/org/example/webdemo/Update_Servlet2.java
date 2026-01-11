package org.example.webdemo;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.*;
import java.sql.SQLException;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;


@WebServlet("/studentDB/update-servlet22")
public class Update_Servlet2 extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello !";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String student_id = request.getParameter("id");
        int id = Integer.parseInt(student_id);

        String name = request.getParameter("name11");
        String email = request.getParameter("email11");
        String password = request.getParameter("password11");
        String country = request.getParameter("country11");

        student s = new student();
        s.setId(id);
        s.setName(name);
        s.setEmail(email);
        s.setPassword(password);
        s.setCountry(country);

        try {
            int num = StudentSQL.update(s);
            if (num > 0) {
                out.println("<h2> updated successfully! </h2>");
                //response.sendRedirect("View_Servlet");
                response.sendRedirect("/WebDemo_war_exploded/webDemo/studentDB/View_Servlet");
            }
            else {

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException  {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String student_id = request.getParameter("id");
        int id = Integer.parseInt(student_id);

        String name = request.getParameter("name11");
        String email = request.getParameter("email11");
        String password = request.getParameter("password11");
        String country = request.getParameter("country11");

        student s = new student();
        s.setId(id);
        s.setName(name);
        s.setEmail(email);
        s.setPassword(password);
        s.setCountry(country);

        try {
            int num = StudentSQL.update(s);
            if (num > 0) {
                out.println("<h2> updated successfully! </h2>");
                //response.sendRedirect("View_Servlet");
                response.sendRedirect("/WebDemo_war_exploded/webDemo/studentDB/View_Servlet");
            }
            else {

            }
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.out.println(e.getMessage());

        } catch (ClassNotFoundException e) {
            //throw new RuntimeException(e);
            System.out.println(e.getMessage());
        }
    }
    public void destroy() {
    }
}