package lk.pasitech.demoee.service.impl;

import lk.pasitech.demoee.db.DbConnection;
import lk.pasitech.demoee.dto.EmployeeDto;
import lk.pasitech.demoee.service.EmployeeService;

import java.sql.*;
import java.util.ArrayList;

import static java.lang.Class.forName;

public class EmployeeServiceImpl implements EmployeeService {

    @Override
    public boolean saveEmployee(EmployeeDto employeeDto) {

        try {

            Connection connection = DbConnection.getDbConnection().getConnection();

            //Create a dynamic query
            PreparedStatement stm = connection.prepareStatement("INSERT INTO employees (name, address, position) VALUES (?,?,?)");
            stm.setObject(1,employeeDto.getName());
            stm.setObject(2,employeeDto.getAddress());
            stm.setObject(3,employeeDto.getPosition());
            //execute query
            return  stm.executeUpdate()>0;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean updateEmployee(EmployeeDto employeeDto) {

        try {
            //load Driver to ram
            Class.forName("com.mysql.cj.jdbc.Driver");

            //create connection with mysql database server
            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/acpt","root","1234");

            //Create a dynamic query
            PreparedStatement stm = connection.prepareStatement("update employees set name=?,address=?,position=? where id_no=?");
            stm.setObject(1,employeeDto.getName());
            stm.setObject(2,employeeDto.getAddress());
            stm.setObject(3,employeeDto.getPosition());
            stm.setObject(4,employeeDto.getIdNo());
            //execute query
            return  stm.executeUpdate()>0;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteEmployee(int idNo) {
        try {
            //load Driver to ram
            Class.forName("com.mysql.cj.jdbc.Driver");

            //create connection with mysql database server
            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/acpt","root","1234");

            //Create a dynamic query
            PreparedStatement stm = connection.prepareStatement("delete from employees where id_no=?");
            stm.setObject(1,idNo);

            //execute query
            return  stm.executeUpdate()>0;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ArrayList<EmployeeDto> getAllEmployee() {
        try {
            //load Driver to ram
            Class.forName("com.mysql.cj.jdbc.Driver");

            //create connection with mysql database server
            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/acpt","root","1234");

            //Create a dynamic query
            PreparedStatement stm = connection.prepareStatement("select * from employees");


            //execute query
            ResultSet resultSet = stm.executeQuery();

            ArrayList<EmployeeDto> list =new ArrayList<>();
            while(resultSet.next())
            {
                list.add(new EmployeeDto(resultSet.getInt(1),resultSet.getString(2),resultSet.getString(3),resultSet.getString(4)));
            }

            return list;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public EmployeeDto searchEmployee(int idNo) {
        try {
            //load Driver to ram
            Class.forName("com.mysql.cj.jdbc.Driver");

            //create connection with mysql database server
            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/acpt","root","1234");

            //Create a dynamic query
            PreparedStatement stm = connection.prepareStatement("select * from employees where id_no=?");
            stm.setObject(1,idNo);

            //execute query
            ResultSet resultSet = stm.executeQuery();
            if (resultSet.next())
            {
                return new EmployeeDto(resultSet.getInt(1),resultSet.getString(2),resultSet.getString(3),resultSet.getString(4));
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }
}
