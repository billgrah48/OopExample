package model;



public class Person {

    private String firstname;

    private String lastname;

    private String email;



    public Person(String firstname, String lastname) {

        this.firstname = firstname;

        this.lastname = lastname;

    }



    public String getFirstname() {

        return this.firstname;

    }



    public void setFirstname(String firstname) {

        this.firstname = firstname;

    }



    public String getLastname() {

        return lastname;

    }



    public void setLastname(String lastname) {

        this.lastname = lastname;

    }



    public String getEmail() {

        return email;

    }



    public void setEmail(String email) {

        this.email = email;

    }



    public String whatTypeAmI() {

        return this.getClass().getSimpleName();

    }

}