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

@WebServlet("/studentDB/update-servlet11")
public class Update_Servlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello !";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter printWriter = response.getWriter();
        PrintWriter out = response.getWriter();
        String student_id = request.getParameter("id");
        int id = Integer.parseInt(student_id);
        try {
            student s = StudentSQL.getStudentID(id);

            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>View Students</title>");
            String ctx1 = request.getContextPath();

            out.println("<link rel='stylesheet' href='" + ctx1 + "/css/bootstrap.css'>");
            out.println("<link rel='stylesheet' href='" + ctx1 + "/css/bootstrap-theme.css'>");
            out.println("</head>");
            printWriter.print("<body>");
          //  printWriter.print("<form action='/studentDB/update-servlet22' method='get'>");
            String ctx = request.getContextPath();

            printWriter.println("<!DOCTYPE html>");
            printWriter.println("<html lang='en'>");
            printWriter.println("<head>");
            printWriter.println("<meta charset='UTF-8'>");
            printWriter.println("<title>Update Student</title>");
            printWriter.println("<link rel='stylesheet' href='" + ctx + "/css/bootstrap.css'>");
            printWriter.println("</head>");
            printWriter.println("<body>");

            printWriter.println("<div class='container' style='margin-top:80px;'>");
            printWriter.println("<h1 class='mb-3'>Update Student</h1>");
            printWriter.println("<p class='lead'>Edit the student information below.</p>");

            printWriter.println("<form method='post' action='" + ctx + "/studentDB/update-servlet22'>");

            /* hidden ID */
            printWriter.println("<input type='hidden' name='id' value='" + s.getId() + "'>");

            /* Name */
            printWriter.println("<div class='mb-3'>");
            printWriter.println("<label class='form-label'>Student Name</label>");
            printWriter.println("<input type='text' name='name11' class='form-control' value='" + s.getName() + "'>");
            printWriter.println("</div>");

            /* Email */
            printWriter.println("<div class='mb-3'>");
            printWriter.println("<label class='form-label'>Email</label>");
            printWriter.println("<input type='email' name='email11' class='form-control' value='" + s.getEmail() + "'>");
            printWriter.println("</div>");

            /* Password */
            printWriter.println("<div class='mb-3'>");
            printWriter.println("<label class='form-label'>Password</label>");
            printWriter.println("<input type='password' id='passwordField' "
                    + "name='password11' class='form-control' "
                    + "value='" + s.getPassword() + "'>");
            printWriter.println("</div>");

            printWriter.println("<div class='form-check mb-3'>");
            printWriter.println("<input class='form-check-input' type='checkbox' "
                    + "id='showPassword' onclick='togglePassword()'>");
            printWriter.println("<label class='form-check-label' for='showPassword'>");
            printWriter.println("Show password");
            printWriter.println("</label>");
            printWriter.println("</div>");

            /* JavaScript */
            printWriter.println("<script>");
            printWriter.println("function togglePassword() {");
            printWriter.println("  var field = document.getElementById('passwordField');");
            printWriter.println("  field.type = field.type === 'password' ? 'text' : 'password';");
            printWriter.println("}");
            printWriter.println("</script>");

            /* Country */
            printWriter.println("<div class='mb-3'>");
            printWriter.println("<label class='form-label'>Country</label>");
            printWriter.println("<input type='text' name='country11' class='form-control' value='" + s.getCountry() + "'>");
            printWriter.println("</div>");

            /* Buttons */
            printWriter.println("<button type='submit' class='btn btn-success me-2'>Update Student</button>");
            printWriter.println("<a href='" + ctx + "/webDemo/studentDB/View_Servlet' class='btn btn-info'>Cancel</a>");

            printWriter.println("</form>");
            printWriter.println("</div>");

            printWriter.println("</body>");
            printWriter.println("</html>");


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
            student student = StudentSQL.getStudentID(id);

            printWriter.print("<head>");
            printWriter.print(" <link href='css/bootstrap.min.css' rel='stylesheet'>");
            printWriter.print(" </head>");
            printWriter.print("<body>");
            printWriter.print("<form action='Update_Servlet2' method='post'>");
            printWriter.print("<table>");
            printWriter.print("<tr><td></td><td><input name='id' value='"+student.getId()+"'/></td></tr>");
            printWriter.print("<tr><td>Name :< /td><td><input type='text' name='name' value='"
                    +student.getName()+"'/></td></tr>");
            printWriter.print("<tr><td>Password :< /td><td><input type='password' name='password' value='"
                    +student.getPassword()+"'/></td></tr>");
            printWriter.print("<tr><td>Email :< /td><td><input type='email' name='email' value='"
                    +student.getEmail()+"'/></td></tr>");
            printWriter.print("<tr><td>Country :< /td><td><input type='text' name='country' value='"
                    +student.getCountry()+"'/></td></tr>");
            printWriter.print("</td></tr>");
            printWriter.print("<tr><td colspan='2'><input type='submit' value='submit '/></td></tr>");
            printWriter.print("</table>");
            printWriter.print("</form>");
            printWriter.print("</body>");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


    }
    public void destroy() {
    }
}