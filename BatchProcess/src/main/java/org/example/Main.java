package org.example;
import org.example.entity.Student;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        String user = "root";
        String password = "Aliva2005@";
        String url = "jdbc:mysql://localhost:3306/testdb";
        Student st1 = new Student(1,"Aliva","java");

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            PreparedStatement prt = con.prepareStatement("insert into student values(?,?,?)");

            prt.setInt(1, st1.id);       // parameterIndex 1
            prt.setString(2, st1.name);  // parameterIndex 2
            prt.setString(3, st1.course);// parameterIndex 3
            prt.addBatch();

            prt.setInt(1, 40);            // parameterIndex 1
            prt.setString(2, "Raman");    // parameterIndex 2
            prt.setString(3, "AiMl");  // parameterIndex 3
            prt.addBatch();

            int[] rows = prt.executeBatch();
            for (int data : rows) {
                System.out.print(data + " |");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}