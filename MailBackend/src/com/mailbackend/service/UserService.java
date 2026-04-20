package com.mailbackend.service;

import com.mailbackend.dao.UserDao;
import com.mailbackend.model.User;

public class UserService {
  private  UserDao ud=new UserDao();
    public void addUser(User u)
    {
        ud.addUser(u);
    }
    public User getUser(String email) {
       return ud.getUser(email);
    }
    public boolean checkMail(String mail)
    {
      return ud.checkMail(mail);
    }
}
