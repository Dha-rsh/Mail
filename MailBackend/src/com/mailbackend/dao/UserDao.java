package com.mailbackend.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mailbackend.model.User;
import com.mailbackend.util.DBConnection;


public class UserDao {
    public void addUser(User u)
    {
        String sql="insert into users(email,password,name) values(?,?,?)";
        try(Connection con=DBConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,u.getEmail());
            ps.setString(2,u.getPassword());
            ps.setString(3,u.getName());
            ps.executeUpdate();
            
        } catch (SQLException e) {
           
            e.printStackTrace();
        }
    }
    public boolean checkMail(String mail)
    {
        String sql="select * from users where email=?";
        try(Connection con=DBConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,mail);
            ResultSet rs=ps.executeQuery();
            return rs.next();
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return false;
    }

    public User getUser(String mail)
    {
        String sql="select * from users where email=?";
        try(Connection con=DBConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,mail);
            ResultSet rs=ps.executeQuery();
            while(rs.next())
            {
                return new User(rs.getInt("id"),rs.getString("email"),rs.getString("password")
,rs.getString("name"));       }
           
            
        } catch (SQLException e) {
           
            e.printStackTrace();
        }
        return null;
    }
}
