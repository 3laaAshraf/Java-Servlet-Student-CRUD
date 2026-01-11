package org.example.webdemo;

public class student {
    private int id;
    private String name;
    private String Password;
    private String Email;
    private String Country;

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getPassword(){
        return Password;
    }
    public void setPassword(String password){
        this.Password = password;
    }

    public String getEmail(){
        return Email;
    }
    public void setEmail(String email){
        this.Email = email;
    }

    public String getCountry(){
        return Country;
    }
    public void setCountry(String country){
        this.Country = country;
    }
}
