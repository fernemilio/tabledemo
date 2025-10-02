package com.tabledemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DatabaseConnections {

    private static final String URL = "jdbc:mysql://localhost:3306/school"; 
    private static final String username = "root";
    private static final String password = "mainfolkdevil";

    public static Connection getConnection() throws SQLException{
        Connection conn = DriverManager.getConnection(URL, username, password);
        return conn;
    }

    public static ObservableList<Students> getStudentsFromDatabase(){
        ObservableList<Students> students = FXCollections.observableArrayList();
        String query = "SELECT * FROM students";


        try (Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int studentid = rs.getInt("studentid");
                String name = rs.getString("name");
                int semester = rs.getInt("semester");
                students.add(new Students(studentid, name, semester));
            }

        } catch (SQLException e) {
            System.err.println("Error fetching data: " + e.getMessage());
            e.printStackTrace();
        }

        return students;


    
    }
}


