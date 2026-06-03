package Hotel.Management.System;


import java.sql.*;

public class conn {
    Connection connection;
    Statement statement;

    public conn(){
        try{
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelMS","root","YOUR_PASSWORD_HERE");
        statement = connection.createStatement();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
