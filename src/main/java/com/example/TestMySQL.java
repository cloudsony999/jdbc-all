package com.example;

import com.example.config.MYSQLHelper;
import com.example.config.OracleUtility;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestMySQL {

    static Connection con;
    static
    {
        try {
            con= MYSQLHelper.makeCon();
            IO.println("Got a connection......................"+con);
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }
        catch (Exception e) {
            IO.println(e.getMessage());
        }
    }
    //fetch all data from emp data
    public void fetchData() throws SQLException {

      //  IO.println("Got a fetching data..................."+con);
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery("select * from empdata");
        while(rs.next())
        {
            IO.println(rs.getString("ename")+" salary "+rs.getInt("salary"));
        }
        con.close();


    }
    static void main() {

        TestMySQL test=new TestMySQL();
        try {
            test.fetchData();
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }
    }
}
