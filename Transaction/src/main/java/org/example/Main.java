package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

            String user = "root";
            String password = "Aliva2005@";
            String url = "jdbc:mysql://localhost:3306/testdb";
            Connection con=null;
            Statement stmt=null;

            try{
                con = DriverManager.getConnection(URL,USER,PASSWORD);
                Scanner sc
                        stmt=con.createStatement();
                        con.setAutocommit(false);
                        stmt=con.createStatement();
                stmt.executeUpdate("update acc_data set ac_balance = ac balance -1000 where ac id")
                        System.out.println("")
                                DatabaseMetadata meta=con.getMetaData();
                System.out.println(meta.getUserName());
                stmt.executeUpdate("update acc_data set ac_balance = ac balance -1000 where ac id")
                        System.out.println("Payment success");
                        con.commit();
            }catch (sqlException e){
                try{
                    System.out.println("Money roll backed to user");
                }
                con.rollback();
                System.out.println("Payment failed");
                throw new RuntimeException(e);
            }


    }
}