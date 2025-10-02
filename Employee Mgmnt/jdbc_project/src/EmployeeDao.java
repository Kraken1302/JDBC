import java.sql.*;
import java.util.ArrayList;

public class EmployeeDao {
    public static void createEmployee(Employee employee) throws SQLException {
        Connection con = DB.connect();
        PreparedStatement ps = con.prepareStatement(Query.insert);
        ps.setInt(1, employee.getId());
        ps.setString(2, employee.getName());
        ps.setString(3, employee.getEmail());
        ps.setInt(4, employee.getSalary());
        ps.executeUpdate();
        ps.close();
        con.close();
    }

    public static ArrayList<Employee> readAllEmployee() throws SQLException {
        ArrayList<Employee> empList = new ArrayList<>();
        Connection con = DB.connect();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(Query.select);

        while (rs.next()) {
            Employee emp = new Employee(rs.getInt("id"), rs.getString("name"), rs.getString("email"), rs.getInt("salary"));
            empList.add(emp);
        }
        rs.close();
        st.close();
        con.close();
        return empList;
    }

    public static void updateEmployee(int id, String newName) throws SQLException {
        Connection con = DB.connect();
        PreparedStatement ps = con.prepareStatement(Query.update);
        ps.setString(1, newName);
        ps.setInt(2, id);
        ps.executeUpdate();
        ps.close();
        con.close();
    }

    public static void deleteEmployee(int id) throws SQLException {
        Connection con = DB.connect();
        PreparedStatement ps = con.prepareStatement(Query.delete);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
        con.close();
    }
}
