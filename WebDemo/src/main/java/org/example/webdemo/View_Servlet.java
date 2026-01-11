package org.example.webdemo;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.*;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/webDemo/studentDB/View_Servlet")
public class View_Servlet extends HttpServlet {


    public void init() {

    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();


        List<student> list = null;
        try {
            list = StudentSQL.getStudents();

            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>View Students</title>");
            String ctx = request.getContextPath();

            out.println("<link rel='stylesheet' href='" + ctx + "/css/bootstrap.css'>");
            out.println("<link rel='stylesheet' href='" + ctx + "/css/bootstrap-theme.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<div class='container mt-4'>");
            out.println("<h2 class='text-center'>Students List</h2>");

            out.println("<table class='table table-bordered table-striped'>");
            out.println("<thead class='table-dark'>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Name</th>");
            out.println("<th>Email</th>");
            out.println("<th>Password</th>");
            out.println("<th>Country</th>");
            out.println("<th class='text-center'>Actions</th>");
            out.println("</tr>");
            out.println("</thead>");
            out.println("<tbody>");

            for (student s : list) {
                out.println("<tr>");
                out.println("<td>" + s.getId() + "</td>");
                out.println("<td>" + s.getName() + "</td>");
                out.println("<td>" + s.getEmail() + "</td>");
                out.println("<td>" + s.getPassword() + "</td>");
                out.println("<td>" + s.getCountry() + "</td>");

                out.println("<td class='text-center'>");

                out.println("<a class='btn btn-md btn-warning me-2' href='"
                        + request.getContextPath()
                        + "/studentDB/update-servlet11?id="
                        + s.getId()
                        + "'>");
                out.println("Edit");
                out.println("</a>");

                out.println("<a class='btn btn-md btn-danger' href='"
                        + request.getContextPath()
                        + "/studentDB/Delete-Servlet11?id="
                        + s.getId()
                        + "' onclick=\"return confirm('Are you sure you want to delete this student?');\">");
                out.println("Delete");
                out.println("</a>");

                out.println("</td>");


                out.println("</tr>");
            }

            out.println("</tbody>");
            out.println("</table>");
            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }



    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");


    }
    public void destroy() {
    }
}