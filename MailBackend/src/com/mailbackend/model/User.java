package com.mailbackend.model;
public class User {
    private int id;
    private String email;
    private String password;
    private String name;
   public User(int id,String email,String password,String name)
    {
        this.id=id;
        this.password=password;
        this.email=email;
        this.name=name;
    }
    public User(String email,String password,String name)
    {
        this.email=email;
        this.password=password;
        this.name=name;
    }

    public void setId(int id)
    {
        this.id=id;
    }
    public int getId()
    {
        return id;
    }
 
  public void setEmail(String email)
    {
        this.email=email;
    }
    public String getEmail()
    {
        return email;
    }
    public void setPassword(String password)
    {
        this.password=password;
    }
    public String getPassword()
    {
        return password;
    }

    public void setName(String name)
    {
        this.name=name;
    }
    public String getName()
    {
        return name;
    }
}
