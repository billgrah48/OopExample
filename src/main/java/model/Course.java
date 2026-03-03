package model;



import java.util.ArrayList;

import java.util.List;



public class Course extends Module {

    private String title;

    private String description;

    private List<Module> modules;

    private List<Administrator> administrators;

    private List<Lecturer> lecturers;

    private List<Student> enrolledStudents;

    private Administrator mainAdministrator;



    // Constructor without a Lecturer parameter, course creation does not require a Lecturer

    public Course(String title, String description) {

        super(title, description);

        this.modules = new ArrayList<>();

        this.administrators = new ArrayList<>();

        this.lecturers = new ArrayList<>();

        this.enrolledStudents = new ArrayList<>();

    }



    // Getter and setter methods for the modules list

    public List<Module> getModules() {

        return modules;

    }



    public void setModules(List<Module> modules) {

        this.modules = modules;

    }



    // Method to add a module

    public void addModule(Module module) {

        modules.add(module);

    }



    // Method to remove a module

    public void removeModule(Module module) {

        modules.remove(module);

    }



    // Method returns all lecturers by iterating through modules

    public List<Lecturer> getAllLecturers() {

        List<Lecturer> allLecturers = new ArrayList<>();

        for (Module module : modules) {

            Lecturer lecturer = module.getLecturer();

            if (lecturer != null && !allLecturers.contains(lecturer)) {

                allLecturers.add(lecturer);

            }

        }

        return allLecturers;

    }



    public Administrator getMainAdministrator() {

        return mainAdministrator;

    }



    public void setMainAdministrator(Administrator mainAdministrator) {

        this.mainAdministrator = mainAdministrator;

    }



    // Method to enroll a student

    public void enrollStudent(Student student) {

        enrolledStudents.add(student);

    }



    // Method to unenroll a student

    public void unenrollStudent(Student student) {

        enrolledStudents.remove(student);

    }



    public List<Student> getEnrolledStudents() {

        return enrolledStudents;

    }



    public void setEnrolledStudents(List<Student> enrolledStudents) {

        this.enrolledStudents = enrolledStudents;

    }



    public List<Administrator> getAdministrators() {

        return this.administrators;

    }



    public void setAdministrators(List<Administrator> administrators) {

        this.administrators = administrators;

    }

}
