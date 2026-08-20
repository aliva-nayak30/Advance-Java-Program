package org.example;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
public class Main {
    public static void main(String[] args) {
        String user = "root";
        String password = "Aliva2005@";
        String url = "jdbc:mysql://localhost:3306/testdb";
        Connection con = null;
        Statement stmt = null;
        try {
            con = DriverManager.getConnection(url, user, password);
            stmt = con.createStatement();
            con.setAutoCommit(false);
            String sql = "UPDATE acc_data SET ac_balance = ac_balance - 1000 WHERE ac_id = 1";
            stmt.executeUpdate(sql);
            var meta = con.getMetaData();
            System.out.println("Connected User: " + meta.getUserName());
            con.commit();
            System.out.println("Payment success");
        } catch (SQLException e) {
            System.out.println("Payment failed");
            try {
                if (con != null) {
                    con.rollback();
                    System.out.println("Money rolled back to user");
                }
            } catch (SQLException rollbackException) {
                rollbackException.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}