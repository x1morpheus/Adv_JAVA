import java.sql.*;

public class Scroll {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "sqlroot"
            );
// //Scrollable and read-only ResultSet
//            Statement stmt = con.createStatement(
//              ResultSet.TYPE_SCROLL_INSENSITIVE,
//             ResultSet.CONCUR_READ_ONLY
//             );

//             ResultSet rs = stmt.executeQuery("SELECT * FROM student");

// // Move to last row
// rs.last();
// System.out.println("Last Student: " + rs.getString("name"));

// // Move backwards
// rs.previous();
// System.out.println("Previous Student: " + rs.getString("name"));

//Scrollable and updatable ResultSet
Statement stmt = con.createStatement(
    ResultSet.TYPE_SCROLL_SENSITIVE,
    ResultSet.CONCUR_UPDATABLE
);

ResultSet rs = stmt.executeQuery("SELECT * FROM student");

// Move to first row
rs.first();

rs.updateInt("age", 30);
rs.updateRow();

System.out.println("Updated!");



            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
