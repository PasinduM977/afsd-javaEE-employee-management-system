package lk.pasitech.demoee.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    private static DbConnection dbConnection;
    private Connection connection;

    private DbConnection() throws ClassNotFoundException, SQLException {
        //load Driver to ram
        Class.forName("com.mysql.cj.jdbc.Driver");

        connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/acpt","root","1234");

    }

    public static DbConnection getDbConnection() throws SQLException, ClassNotFoundException {
        if (dbConnection==null)
        {
            dbConnection=new DbConnection();
        }
        return dbConnection;
    }

    public Connection getConnection()
    {
        return connection;
    }
}
