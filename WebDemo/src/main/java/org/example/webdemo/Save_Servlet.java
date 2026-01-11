package org.example.webdemo;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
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


@WebServlet("/studentDB/save-servlet11")
public class Save_Servlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello !";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException  {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String name = request.getParameter("name11");
        String email = request.getParameter("email11");
        String password = request.getParameter("password11");
        String country = request.getParameter("country11");

        student s = new student();
        s.setName(name);
        s.setEmail(email);
        s.setPassword(password);
        s.setCountry(country);

        try {

            int num = StudentSQL.save(s);
            if (num > 0) {

                //out.println("<h2> Saved successfully! </h2>");
                request.getRequestDispatcher("forDBproject.html");
                System.out.println(request.getContextPath());
                String path = request.getContextPath() + "/webDemo/studentDB/View_Servlet";
                response.sendRedirect(path);
            }
            else {
                out.println("Sorry!");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


    }
    public void destroy() {
    }
}