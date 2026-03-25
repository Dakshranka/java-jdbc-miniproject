import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao {
    Connection connection;
    public EmployeeDaoImpl(){
        connection=ConnectionFactory.getConnection();
    }
    @Override
    public void addEmployee(Employee employee) throws SQLException {
        String sql="INSERT INTO employee (name,email) VALUES(?,?)";
        PreparedStatement preparedStatement=connection.prepareStatement(sql);
        preparedStatement.setString(1,employee.getName());
        preparedStatement.setString(2,employee.getEmail());
        int count=preparedStatement.executeUpdate();
        System.out.println("Rows affected: "+count);
        if(count>0){
            System.out.println("Emplloyee Added Succesfully");
        }
        else{
            System.out.println("Employee not added");
        }
    }

    @Override
    public void updateEmployee(Employee employee) throws SQLException {
        String sql="Update employee set name=?, email=? where id=?";
        PreparedStatement pr1=connection.prepareStatement(sql);
        pr1.setString(1,employee.getName());
        pr1.setString(2, employee.getEmail());
        pr1.setInt(3,employee.getId());
        int count=pr1.executeUpdate();
        System.out.println("Rows updated count= "+count);
    }

    @Override
    public void deleteEmployee(int id) throws SQLException {
        String sql="DELETE FROM employee where id=?";
        PreparedStatement pr1=connection.prepareStatement(sql);
        pr1.setInt(1,id);
        int count=pr1.executeUpdate();
        System.out.println("Row deleted "+count);

    }

    @Override
    public List<Employee> getAllEmployees() throws SQLException {
        String sql = "SELECT * FROM employee";
        PreparedStatement pr1=connection.prepareStatement(sql);
        ResultSet resultSet = pr1.executeQuery();
        List<Employee>list=new ArrayList<>();
        while(resultSet.next()){
            Employee emp=new Employee();
            emp.setId(resultSet.getInt("id"));
            emp.setName(resultSet.getString("name"));
            emp.setEmail(resultSet.getString("email"));
            list.add(emp);
        }

        return list;
    }

    @Override
    public Employee getEmployeeById(int id) throws SQLException {
        String sql="select * from employee where id=?";
        PreparedStatement pr1=connection.prepareStatement(sql);
        pr1.setInt(1,id);
        ResultSet resultSet=pr1.executeQuery();
        if(resultSet.next()){
            Employee emp=new Employee();
            emp.setId(resultSet.getInt("id"));
            emp.setName(resultSet.getString("name"));
            emp.setEmail(resultSet.getString("email"));
            return emp;

        }

        return null;
    }
}
