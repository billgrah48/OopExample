// Student.java
package model;



public class Student extends Person {

    private int studentId;


    public Student(String firstname, String lastname, int studentId) {

        super(firstname, lastname);

        this.studentId = studentId;

    }



    public int getStudentId() {

        return this.studentId;

    }



    public void setStudentId(int studentId) {

        this.studentId = studentId;

    }

} 