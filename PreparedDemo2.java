import java.sql.*;
import java.util.Scanner;
class PreparedDemo2 {
    public static void main(String[] args) throws Exception {

        // Load SQLite JDBC Driver
        Class.forName("org.sqlite.JDBC");

        // Connect to SQLite database
        Connection con = DriverManager.getConnection("jdbc:sqlite:/Users/aeguruvishnuvardhan/Documents/Sqlite/univ.db");

        // SQL with placeholders
        String sql = "SELECT RollNumber, Name, City FROM Student WHERE City = ? AND DeptNo = ?";

        // Create PreparedStatement
        PreparedStatement ps = con.prepareStatement(sql);

        Scanner input = new Scanner(System.in);

        int dno =input.nextInt();
      //  String s= input.nextLine();
        ps.setString(1, "Delhi");   // 1st ?
        ps.setInt(2, dno);           // 2nd ?

        // Execute query
        ResultSet rs = ps.executeQuery();

        // Process result
        while (rs.next()) {
            System.out.println(
                rs.getInt("RollNumber") + " " +
                rs.getString("Name")  //+ " " +
                // rs.getString("City")+" "+
                // rs.getInt("DeptNo")
            );
        }

        // Close resources
        rs.close();
        ps.close();
        con.close();
    }
}
