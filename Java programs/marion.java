
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmployeeRetriever {
    public static void main(String[] args) {
        String jdbcUrl = "jdbc:mysql://localhost:3306/your_database"; // Update with your DB details
        String user = "your_username"; // Your DB username
        String password = "your_password"; // Your DB password
        
        try (Connection connection = DriverManager.getConnection(jdbcUrl, user, password);
             Statement statement = connection.createStatement()) {

            String sql = "SELECT EmployeeID, EmployeeName, Designation FROM employee";
            ResultSet resultSet = statement.executeQuery(sql);
            
            while (resultSet.next()) {
                int employeeId = resultSet.getInt("EmployeeID");
                String employeeName = resultSet.getString("EmployeeName");
                String designation = resultSet.getString("Designation");
                System.out.println("ID: " + employeeId + ", Name: " + employeeName + ", Designation: " + designation);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}