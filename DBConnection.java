import java.sql.*;

public class DBConnection {

    public static Connection getConnection() {

        try {
            // 🔥 ADD THIS LINE
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/shopping_cart";
            String user = "root";
            String password = "vijay";   // your MySQL password

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");
            return con;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}