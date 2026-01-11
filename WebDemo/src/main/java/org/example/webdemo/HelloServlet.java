package org.example.webdemo;
import java.io.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;


@WebServlet(name = "helloServlet", value = "/hello-servlet11")
public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello !";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");


        //  printwriter.println("<html><body>");
       // printwriter.println("<h1>" + message + "</h1>");
        String myName1 = request.getParameter("name1");
        // in URL http://localhost:8080/WebDemo_war_exploded/hello-servlet11?name1=Alaa
        String myName2 = request.getParameter("name2");
      //  int age = request.getParameter("age1");
        String age = request.getParameter("age1");

        PrintWriter printwriter = response.getWriter();
         printwriter.println( "Hello : " + myName1 + "  "+ myName2 + "  his age "+ age );

       // printwriter.println("</body></html>");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        String userName = request.getParameter("user11");
        String password = request.getParameter("password11");

        PrintWriter out = response.getWriter();
        out.println("hello " +  userName + " !");
        out.println("your pass : " + password);

    }
    public void destroy() {
    }
}