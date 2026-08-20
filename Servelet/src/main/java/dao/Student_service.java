package dao;
import entity.Student;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class Student_service {
    private static Connection con = null;
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/st1",
                    "root",
                    "Aliva2005@"
            );
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static int register(Student student) {
        String sql = "INSERT INTO student VALUES(?,?,?,?)";
        try {
            PreparedStatement st = con.prepareStatement(sql);
            st.setInt(1, student.getId());
            st.setString(2, student.getName());
            st.setString(3, student.getEmail());
            st.setInt(4, student.getRegno());
            int rows = st.executeUpdate();
            System.out.println(rows + " row inserted");
            return rows;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    public static boolean login(String email, int regno) {
        String sql = "SELECT * FROM student WHERE email = ? AND regno = ?";
        try {
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, email);
            st.setInt(2, regno);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}