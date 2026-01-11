package org.example.webdemo;
import java.io.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;


@WebServlet(name = "Send_Redircet", value = "/Send_Redircet14")
public class Send_Redircet extends HttpServlet{
    private String message;

    public void init() {
        message = "Hello !";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        response.setContentType("text/html");

        String name = request.getParameter("search_name");
        response.sendRedirect("https://www.google.com/search?q="+name);
    }


    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

    }


    public void destroy() {
    }
}