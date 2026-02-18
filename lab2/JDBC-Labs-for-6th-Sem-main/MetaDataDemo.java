import java.sql.*;

public class MetaDataDemo {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "sqlroot";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM student");

            // Use fully qualified name to avoid confusion
            java.sql.ResultSetMetaData md = rs.getMetaData();

            int count = md.getColumnCount();

            System.out.println("Total Columns: " + count);
            System.out.println("----- Column Details -----");

            for (int i = 1; i <= count; i++) {
                System.out.println(
                    md.getColumnName(i) + " → " + md.getColumnTypeName(i)
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
