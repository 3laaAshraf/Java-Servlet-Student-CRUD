package org.example.webdemo;
import java.io.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "UserProfiles", value = "/User-Profiles13")
public class UserProfiles extends HttpServlet{
    private String message;
    public void init() {
        message = "Hello !";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{}


    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException{
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String username = request.getParameter("user123");
        out.println("Welcome in user profile area ");
        out.println(username + " !");
    }
    public void destroy() {
    }

}
