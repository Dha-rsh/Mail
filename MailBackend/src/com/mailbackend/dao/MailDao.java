package com.mailbackend.dao;

import com.mailbackend.dto.MailDTO;
import com.mailbackend.model.Mail;
import com.mailbackend.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MailDao {

    public boolean addMail(Mail m) {
        
        String sql="insert into mails (sender,receiver,subject,msg,seen) values (?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, m.getSender());
            ps.setInt(2, m.getReceiver());
            ps.setString(3, m.getSubject());
            ps.setString(4, m.getMsg());
            ps.setBoolean(5, false);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public Mail getMailById(int id) {
        String sql = "select * from mails where id=?";

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Mail(
                        rs.getInt("id"),
                        rs.getInt("sender"),
                        rs.getInt("receiver"),
                        rs.getString("subject"),
                        rs.getString("msg"),
                        rs.getTimestamp("time"),
                        rs.getBoolean("seen")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean deleteMail(int id) {
        String sql = "delete from mails where id=?";

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean markAsRead(int id) {
        String sql = "update mails set seen=true where id=?";

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<MailDTO> getMailsByUserId(int userId) {
    List<MailDTO> list = new ArrayList<>();

    String sql = "select m.*,u.name from mails m join users u on u.id=m.receiver where receiver = ? order by time desc";

    try (Connection con = DBConnection.getConnection()) {
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            MailDTO m = new MailDTO(
                    rs.getInt("id"),
                    rs.getInt("sender"),
                    rs.getInt("receiver"),
                    rs.getString("name"),
                    rs.getString("subject"),
                    rs.getString("msg"),
                    rs.getTimestamp("time"),
                    rs.getBoolean("seen")
            );

            list.add(m);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

public int getRec(String mail)
{
    String sql="select id from users where email=?";
    try (Connection con = DBConnection.getConnection()) {
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, mail);
        ResultSet rs=ps.executeQuery();
        while(rs.next())
        {
            return rs.getInt("id");
        }
    }catch(Exception e)
    {
        e.printStackTrace();
    }
    return -1;
}

public List<MailDTO> getSentMail(int userId) {
    List<MailDTO> list = new ArrayList<>();

    String sql = "select m.*,u.name from mails m join users u on u.id=m.receiver where sender = ? order by time desc";

    try (Connection con = DBConnection.getConnection()) {
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();


        while (rs.next()) {
            MailDTO m = new MailDTO(
                    rs.getInt("id"),
                    rs.getInt("sender"),
                    rs.getInt("receiver"),
                    rs.getString("name"),
                    rs.getString("subject"),
                    rs.getString("msg"),
                    rs.getTimestamp("time"),
                    rs.getBoolean("seen")
            );

            list.add(m);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}


}