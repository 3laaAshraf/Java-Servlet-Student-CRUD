package org.example.webdemo;
import java.sql.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentSQL {


    public static Connection getConn()  {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/servletdb", "root", "rootroot");
        } catch(SQLException e) {
            e.printStackTrace(); // prints exact reason
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // forces driver load
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return con;
    }

    public static int save(student s) throws SQLException, ClassNotFoundException {
        int st = 0;
        String sql =
                "INSERT INTO `studentinfo`(`name`, `password`, `email`, `country`) VALUES (?,?,?,?)";
        Connection con = StudentSQL.getConn();
        PreparedStatement PS = con.prepareStatement(sql);
        PS.setString(1, s.getName());
        PS.setString(2, s.getPassword());
        PS.setString(3, s.getEmail());
        PS.setString(4, s.getCountry());
        st = PS.executeUpdate();
        con.close();
        return st;
    }

    public static int update(student s) throws SQLException, ClassNotFoundException {
        int st = 0;
        String sql =
                "UPDATE `studentinfo` SET `name`=?,`password`=?,`email`=?,`country`=? WHERE id = ?";
        Connection con = StudentSQL.getConn();
        PreparedStatement preparedStatement = con.prepareStatement(sql);
        preparedStatement.setString(1, s.getName());
        preparedStatement.setString(2, s.getPassword());
        preparedStatement.setString(3, s.getEmail());
        preparedStatement.setString(4, s.getCountry());
        preparedStatement.setInt(5, s.getId());

        st = preparedStatement.executeUpdate();
        con.close();
        return st;
    }

    public static int delete(int id) throws SQLException, ClassNotFoundException {
        int st = 0;
        String sql =
                "DELETE FROM `studentinfo` WHERE id=?";
        Connection con = StudentSQL.getConn();
        PreparedStatement preparedStatement = con.prepareStatement(sql);
        preparedStatement.setInt(1, id);

        st = preparedStatement.executeUpdate();
        con.close();
        return st;
    }

    public static student getStudentID(int id) throws SQLException, ClassNotFoundException {
        student s = new student();
        String sql =
                "SELECT * FROM `studentinfo` WHERE id = ?";
        Connection con = StudentSQL.getConn();
        PreparedStatement preparedStatement = con.prepareStatement(sql);
        preparedStatement.setInt(1, id);
        ResultSet rs = preparedStatement.executeQuery();
        if (rs.next()) {
            s.setId(rs.getInt(1));
            s.setName(rs.getString(2));
            s.setPassword(rs.getString(3));
            s.setEmail(rs.getString(4));
            s.setCountry(rs.getString(5));

        }
        con.close();
        return s;
    }

    public static List<student> getStudents() throws SQLException, ClassNotFoundException {
        List<student> studentList = new ArrayList<student>();

        String sql = "SELECT * FROM `studentinfo`";
        Connection con = StudentSQL.getConn();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            student s = new student();
            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setPassword(rs.getString("password"));
            s.setEmail(rs.getString("email"));
            s.setCountry(rs.getString("country"));

            studentList.add(s);

        }
        return studentList;

    }

}
