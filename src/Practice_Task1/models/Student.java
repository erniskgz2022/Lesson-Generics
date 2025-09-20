package Practice_Task1.models;

import Practice_Task1.db.GenerateId;

public class Student {
    private Long id;
    private String name;
    private String lastName;
    private String phoneNumber;
    private String email;

    public Student() {
    }

    public Student( String name, String lastName, String phoneNumber, String email) {
        this.id = GenerateId.genStudentId();
        this.name = name;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getlastName() {
        return lastName;
    }

    public void setlastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "\n~~~~~Student~~~~~" +
                "\nID: " + id +
                "\nName: " + name +
                "\nFull Name: '" + lastName +
                "\nPhone Number: " + phoneNumber +
                "\nEmail: " + email  ;
    }

}
