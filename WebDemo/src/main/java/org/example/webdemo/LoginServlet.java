package org.example.webdemo;
import java.io.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;


@WebServlet(name = "loginServlet", value = "/login-servlet12")
public class LoginServlet extends HttpServlet{
    private String message;

    public void init() {
        message = "Hello !";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        response.setContentType("text/html");

        String userName = request.getParameter("user123");
        String password = request.getParameter("password123");

        PrintWriter out = response.getWriter();
        if(password.equals("157")){
            RequestDispatcher rd1 = request.getRequestDispatcher("User-Profiles13");
            rd1.forward(request,response);

            out.println("hello : " +  userName + " !");
            out.println("your pass : " + password);

        }
        else {
            out.println("Please Check Your Password");
            RequestDispatcher rd2 = request.getRequestDispatcher("/forLogin.html");
            rd2.include(request,response);
        }
    }

    public void destroy() {
    }
}
