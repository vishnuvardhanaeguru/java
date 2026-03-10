import java.sql.*;
class Database {
    public static void main(String args[]) throws Exception {

        // Load SQLite JDBC Driver
        Class.forName("org.sqlite.JDBC");

        // Correct JDBC URL
        Connection con = DriverManager.getConnection("jdbc:sqlite:C:/SqlLite/univ.db");

        Statement stm = con.createStatement();
        ResultSet rs = stm.executeQuery("SELECT * FROM Student");

        int roll;
        String name;

        while (rs.next()) {
            roll = rs.getInt("RollNumber");
            name = rs.getString("Name");
            System.out.println(roll + " " + name);
        }

        rs.close();
        stm.close();
        con.close();
    }
}