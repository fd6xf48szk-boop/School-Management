package Model;

import java.util.Date;

public abstract class Person {
    private int id;
    private String firstName;
    private String lastName;
    private Date birthDate;
    private String phone;
    private String address;
    private String gender;
    private String cin;
    
    public Person() {}
    
    public Person(int id, String firstName, String lastName, Date birthDate,
                  String phone, String address, String gender, String cin) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.phone = phone;
        this.address = address;
        this.gender = gender;
        this.cin = cin;
    }
    
    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }
}
