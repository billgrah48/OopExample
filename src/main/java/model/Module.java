package model;



import java.util.ArrayList;

import java.util.List;



public class Module {

    private String title;

    private String description;

    private Lecturer lecturer;



    // Constructor with no Lecturer

    public Module(String title, String description) {

        this.title = title;

        this.description = description;

    }



    // Constructor with a Lecturer

    public Module(String title, String description, Lecturer lecturer) {

        this.title = title;

        this.description = description;

        this.lecturer = lecturer;

    }



    // Getter and setter methods for Lecturer

    public Lecturer getLecturer() {

        return lecturer;

    }



    public void setLecturer(Lecturer lecturer) {

        this.lecturer = lecturer;

    }



    // Additional getter and setters for other fields

    public String getTitle() {

        return title;

    }



    public void setTitle(String title) {

        this.title = title;

    }



    public String getDescription() {

        return description;

    }



    public void setDescription(String description) {

        this.description = description;

    }



}