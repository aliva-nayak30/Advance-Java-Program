package org.example;

import java.sql.*;
import java.util.Scanner;
public class Main {
    static final String URL = "jdbc:mysql://localhost:3306/Stock_market";
    static final String USER = "root";
    static final String PASSWORD = "Aliva2005@";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            int choice;

            do {
                System.out.println("\nSTOCK MARKET--- /");
               // System.out.println("1. Register new investor");
                System.out.println("1. Deposit money");
                System.out.println("2. Withdraw money");
                System.out.println("3. Buy shares");
                System.out.println("4. Sell shares");
                System.out.println("5. View portfolio");
                System.out.println("6. View Transaction history");
                System.out.println("7. Check balance");
                System.out.println("8. Exit");
                System.out.print("Enter Choice : ");

                choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        deposit(con, sc);
                        break;
                    case 2:
                        withdraw(con, sc);
                        break;
                    case 3:
                        buyShares(con, sc);
                        break;
                    case 4:
                        sellShares(con, sc);
                        break;
                    case 5:
                        viewPortfolio(con);
                        break;
                    case 6:
                        transactionHistory(con);
                        break;
                    case 7:
                        checkBalance(con, sc);
                        break;

                    case 8:
                        System.out.println("Transaction fail");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 8);

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    static void deposit(Connection con, Scanner sc) {

        try {

            System.out.print("Investor ID : ");
            int id = sc.nextInt();

            System.out.print("Amount : ");
            int amount = sc.nextInt();

            PreparedStatement ps = con.prepareStatement("update investor1 set balance=balance+? where investor_id=?");

            ps.setInt(1, amount);
            ps.setInt(2, id);
            int i = ps.executeUpdate();
            if (i > 0)
                System.out.println("Money Deposited");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    static void withdraw(Connection con, Scanner sc) {
        try {
            System.out.print("Investor ID : ");
            int id = sc.nextInt();
            System.out.print("Amount : ");
            int amount = sc.nextInt();
            PreparedStatement ps = con.prepareStatement("update investor1 set balance=balance-? where investor_id=?");

            ps.setInt(1, amount);
            ps.setInt(2, id);
            int i = ps.executeUpdate();
            if (i > 0)
                System.out.println("Money Withdraw");
        } catch (Exception e) {
            System.out.println(e);
        }

    }
    static void buyShares(Connection con, Scanner sc) {
        PreparedStatement ps = null;
        Savepoint sp = null;
        try {
            con.setAutoCommit(false);
            ps = con.prepareStatement("insert into portfolio3(portfolio_id,investor_id,company_name,quantity) values(?,?,?,?)");

            System.out.print("How many shares to buy : ");
            int n = sc.nextInt();
            for (int i = 1; i <= n; i++) {
                System.out.print("Portfolio ID : ");
                ps.setInt(1, sc.nextInt());
                System.out.print("Investor ID : ");
                ps.setInt(2, sc.nextInt());
                sc.nextLine();
                System.out.print("Company Name : ");
                ps.setString(3, sc.nextLine());
                System.out.print("Quantity : ");
                ps.setInt(4, sc.nextInt());
                ps.addBatch();
            }

            ps.executeBatch();
            sp = con.setSavepoint();

            con.commit();
            System.out.println("Shares Purchased ");

        } catch (Exception e) {
            try {
                if (sp != null)
                    con.rollback(sp);
                else
                    con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            System.out.println("Transaction Failed");
        }
    }
    static void sellShares(Connection con, Scanner sc) {
        try {
            System.out.print("Portfolio ID : ");
            int id = sc.nextInt();
            PreparedStatement ps = con.prepareStatement("delete from portfolio3 where portfolio_id=?");
            ps.setInt(1, id);
            int i = ps.executeUpdate();
            if (i > 0)
                System.out.println("Share Sold");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    static void viewPortfolio(Connection con) {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from portfolio3");
            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " " + rs.getInt(2) + " " + rs.getString(3) + " " + rs.getInt(4));
            }

        } catch (Exception e) {
            System.out.println(e);
        }

    }
    static void transactionHistory(Connection con) {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from stock_transaction");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getInt(2) + " " + rs.getString(3) + " " + rs.getInt(4));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    static void checkBalance(Connection con, Scanner sc) {
        try {
            System.out.print("Investor ID : ");
            int id = sc.nextInt();
            PreparedStatement ps = con.prepareStatement("select balance from investor1 where investor_id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Balance = " + rs.getDouble("balance"));
            }
        } catch (Exception e) {
            System.out.println(e);
        }

    }

}