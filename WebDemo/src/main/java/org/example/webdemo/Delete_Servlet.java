package org.example.webdemo;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.*;
import java.sql.SQLException;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/studentDB/Delete-Servlet11")
public class Delete_Servlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello !";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        PrintWriter printWriter = response.getWriter();

        String student_id = request.getParameter("id");
        int id = Integer.parseInt(student_id);

        try {
            StudentSQL.delete(id);
            response.sendRedirect("/WebDemo_war_exploded/webDemo/studentDB/View_Servlet");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        PrintWriter printWriter = response.getWriter();

        String student_id = request.getParameter("id");
        int id = Integer.parseInt(student_id);

        try {
            StudentSQL.delete(id);
            response.sendRedirect("View_Servlet");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


    }
    public void destroy() {
    }
}