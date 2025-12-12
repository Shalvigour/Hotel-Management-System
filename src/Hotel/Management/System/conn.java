package Hotel.Management.System;


import java.sql.*;

public class con {
    Connection connection;
    Statement statement;

    public con(){
        try{
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelMS","root","@Ritugour123");
        statement = connection.createStatement();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
