package com.example;

import com.example.config.OracleUtility;

import javax.swing.*;
import java.sql.*;

public class Test {
    static Connection con;
    static
    {
        try {
            con=OracleUtility.makeCon();
            IO.println("Got a connection......................");
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }
        catch (Exception e) {
            IO.println(e.getMessage());
        }
    }
    //fetch all data from emp data
    public void fetchData() throws SQLException {
        IO.println("Got a fetching data..................."+con);
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery("select * from sutavro_emp");
        while(rs.next())
        {
            IO.println(rs.getString("ename")+" salary "+rs.getInt("sal")+" job "+rs.getString("job"));
        }
        con.close();

    }
    //fetch all data from emp data
    public void fetchDataAny(String ename,String job) throws SQLException {
        IO.println("Got a fetching data..................."+con);
        PreparedStatement ps=con.prepareStatement("select ename,sal,job from sutavro_emp where ename=? and job=?");
        ps.setString(1,ename);
        ps.setString(2,job);
        ResultSet rs=ps.executeQuery();
        rs.next();
        IO.println(rs.getString("ename")+" salary "+rs.getInt("sal")+" job "+rs.getString("job"));
        con.close();
    }

    //fetch all data from emp data
    public void createTable() throws SQLException {
        Statement st=con.createStatement();
        int noOfRowsAffected=st.executeUpdate("CREATE TABLE EMPTESTING(EMPNO NUMBER PRIMARY KEY,ENAME VARCHAR2(22),SAL NUMBER)");
        IO.println("Table Created Successfully..."+noOfRowsAffected);
        con.close();
    }
    //fetch all data from emp data
    public void insertTable() throws SQLException {
        Statement st=con.createStatement();
        con.setAutoCommit(false);
        PreparedStatement ps=con.prepareStatement("INSERT INTO EMPTESTING VALUES(?,?,?)");
        ps.setInt(1,10);
        ps.setString(2,"amitava");
        ps.setInt(3,20000);
        ps.executeUpdate();

        IO.println("Insertng again...");

        ps.setInt(1,20);
        ps.setString(2,"binit");
        ps.setInt(3,22000);
        ps.executeUpdate();
        con.commit();
        //con.rollback();

        IO.println("----------------------------------------------");
        con.close();
    }


    public void updateTable(String ename) throws SQLException {
        Statement st=con.createStatement();
        con.setAutoCommit(false);
        PreparedStatement ps=con.prepareStatement("update EMPTESTING set SAL=? where ename=?");
        ps.setInt(1,30000);
        ps.setString(2,ename);
        int x=ps.executeUpdate();
        if(x==1)
                    IO.println("salary updated successfully...");

        con.commit();
        IO.println("----------------------------------------------");
        con.close();
    }

    public void deleteTable(int empno) throws SQLException {
        Statement st=con.createStatement();
        con.setAutoCommit(false);
        PreparedStatement ps=con.prepareStatement("delete EMPTESTING where empno=?");
        ps.setInt(1,empno);

        int x=ps.executeUpdate();
        if(x==1)
            IO.println("deleted successfully...");

        con.commit();
        IO.println("----------------------------------------------");
        con.close();
    }
    static void main() {
        IO.println("Hello World");
        Test test = new Test();
        try {
            //test.fetchData();
            //test.fetchDataAny(JOptionPane.showInputDialog("name pls"),JOptionPane.showInputDialog("job pls"));
            //test.createTable();
         //   test.insertTable();
            test.deleteTable(Integer.parseInt(JOptionPane.showInputDialog("Enter empno")));
            test.updateTable(JOptionPane.showInputDialog("kar maine?","type kr...."));
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }


    }
}
