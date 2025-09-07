import java.sql.*;

public class employee {
    public static void main(String[] args) {
        // Database credentials
        String url = "jdbc:mysql://localhost:3306/company";  // "company" = DB name
        String user = "root";   // MySQL username
        String password = "Aswin3112@";  // <-- உன் MySQL password

        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to MySQL
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to Database\n");

            Statement stmt = con.createStatement();

            // ---------------- A ----------------
            System.out.println("A) Employees with salary >= 2200");
            ResultSet rs = stmt.executeQuery("SELECT ename, sal FROM employee WHERE sal >= 2200");
            while (rs.next()) {
                System.out.println(rs.getString("ename") + "\t" + rs.getDouble("sal"));
            }
            System.out.println("\n-----------------------------------\n");

            // ---------------- B ----------------
            System.out.println("B) Employees with no commission");
            rs = stmt.executeQuery("SELECT * FROM employee WHERE comm IS NULL OR comm = 0");
            while (rs.next()) {
                System.out.println(rs.getString("ename") + "\t" + rs.getDouble("sal"));
            }
            System.out.println("\n-----------------------------------\n");

            // ---------------- C ----------------
            System.out.println("C) Employees whose salary NOT between 2500 and 4000");
            rs = stmt.executeQuery("SELECT ename, sal FROM employee WHERE sal NOT BETWEEN 2500 AND 4000");
            while (rs.next()) {
                System.out.println(rs.getString("ename") + "\t" + rs.getDouble("sal"));
            }
            System.out.println("\n-----------------------------------\n");

            // ---------------- D ----------------
            System.out.println("D) Employees with no manager");
            rs = stmt.executeQuery("SELECT ename, job, sal FROM employee WHERE mgr IS NULL");
            while (rs.next()) {
                System.out.println(rs.getString("ename") + "\t" + rs.getString("job") + "\t" + rs.getDouble("sal"));
            }
            System.out.println("\n-----------------------------------\n");

            // ---------------- E ----------------
            System.out.println("E) Employees whose name has 'A' in 3rd position");
            rs = stmt.executeQuery("SELECT ename FROM employee WHERE ename LIKE '__A%'");
            while (rs.next()) {
                System.out.println(rs.getString("ename"));
            }
            System.out.println("\n-----------------------------------\n");

            // ---------------- F ----------------
            System.out.println("F) Employees whose name ends with 'T'");
            rs = stmt.executeQuery("SELECT ename FROM employee WHERE ename LIKE '%T'");
            while (rs.next()) {
                System.out.println(rs.getString("ename"));
            }
            System.out.println("\n-----------------------------------\n");

            // Close connection
            rs.close();
            stmt.close();
            con.close();
            System.out.println("✅ Connection Closed");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
