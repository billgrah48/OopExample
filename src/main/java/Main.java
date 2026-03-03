import model.Administrator;

import model.Course;

import model.Module;

import model.Lecturer;

import model.Student;



import java.util.ArrayList;



public class Main {

    public static void main(String[] args) {



        //define our admin team 

        Administrator Michael = new Administrator("Michael","Mearns", 60038);

        Administrator Jeff = new Administrator("Jeffrey","Smyth", 60037);



        System.out.println("Michael: "+Michael.whatTypeAmI());



        // create a List of Administrators 

        ArrayList<Administrator> administrators = new ArrayList<>();

        administrators.add(Michael);

        administrators.add(Jeff);



        //define lecturers 

        Lecturer Mark = new Lecturer("Mark","Balmer",60030);

        Lecturer Chris = new Lecturer("Chris","Matchett",60029);

        Lecturer Siobhan = new Lecturer("Siobhan","Mulvenna",60028);



        System.out.println("Siobhan: "+Siobhan.whatTypeAmI());



        //define our course 

        Course course = new Course("Version 1 (6)","Digital Engineering Assured Skills Academy");



        //define the modules 

        Module Java = new Module("Java","Learn all about Java Programming");

        Module AZ900 = new Module("AZ900","Learn all about Cloud Computing");

        Module Agile = new Module("Intro to Agile Project Management","Learn all about Agile Project Management");

        Module EmSoIntelligence = new Module("Emotional and Social Intelligence in work","Learn all about Emotional and Social Intelligence in work");



        Java.setLecturer(Mark);

        AZ900.setLecturer(Mark);

        Agile.setLecturer(Chris);

        EmSoIntelligence.setLecturer(Siobhan);



        // add admin team to course 

        course.setAdministrators(administrators);

        course.setMainAdministrator(Michael);



        //add the modules 

        course.addModule(Java);

        course.addModule(AZ900);

        course.addModule(Agile);

        course.addModule(EmSoIntelligence);



        //define students 

        Student Adam = new Student("Adam","McConnell",50102790);

        Student Ben = new Student("Ben","Mackay",50129557);

        Student Christopher = new Student("Christopher","Loughery",50118328);

        Student Colleen = new Student("Colleen","Bradley",50129353);

        Student Daniel = new Student("Daniel","Harrison",50129725);

        Student Dovydas = new Student("Dovydas","Liutvinas",50129487);

        Student Gail = new Student("Gail","Mazongo",50114067);

        Student George = new Student("George","Peters",50129709);

        Student Jack = new Student("Jack","Campbell",50129560);

        Student James = new Student("James","JamesÓ Meallaigh",50113032);

        Student Jerry = new Student("Jerry","Martin",50129385);

        Student Joli = new Student("Joli","Dunlop",50017047);

        Student Jonathan = new Student("Jonathan","Wilson",50129699);

        Student Jordon = new Student("Jordon","Snell",50129416);

        Student MarkR = new Student("Mark","Riley",50129589);

        Student Matthew = new Student("Matthew","Graham",50129722);

        Student Sinead = new Student("Sinead","McParland",50089928);

        Student Valterclei = new Student("Valterclei","Lemes de Oliveira",50038113);



        System.out.println("Valterclei: "+Valterclei.whatTypeAmI());



        course.enrollStudent(Adam);

        course.enrollStudent(Ben);

        course.enrollStudent(Christopher);

        course.enrollStudent(Colleen);

        course.enrollStudent(Daniel);

        course.enrollStudent(Dovydas);

        course.enrollStudent(Gail);

        course.enrollStudent(George);

        course.enrollStudent(Jack);

        course.enrollStudent(James);

        course.enrollStudent(Jerry);

        course.enrollStudent(Joli);

        course.enrollStudent(Jonathan);

        course.enrollStudent(Jordon);

        course.enrollStudent(MarkR);

        course.enrollStudent(Matthew);

        course.enrollStudent(Sinead);

        course.enrollStudent(Valterclei);



        System.out.println("\nCourse created: " + course.getTitle());

        System.out.println(course.getDescription());



        System.out.println("\nCourse modules:");

        if(course.getModules() != null) {

            for(Module module : course.getModules()) {

                System.out.println(module.getTitle()+": "+module.getDescription());

                if(module.getLecturer() != null) {

                    Lecturer lecturer = module.getLecturer();

                    if(lecturer.getFirstname() != null && lecturer.getLastname() != null) {

                        System.out.println("Lecturer: "+lecturer.getFirstname()+": "+lecturer.getLastname());

                    }

                }

                else {

                    System.out.println("No Lecturer has been set.");

                }

                System.out.println();

            }

        }

        else {

            System.out.println("No Modules are set.");

        }



        if(course.getEnrolledStudents() != null) {

            System.out.println("\nStudents:");

            for(Student student : course.getEnrolledStudents()) {

                System.out.println(student.getFirstname()+" "+student.getLastname()+": "+student.getStudentId());

            }

        }

        else {

            System.out.println("No students have been enrolled on the course.");

        }



        if(course.getAllLecturers() != null) {

            System.out.println("\nCourse lecturers");

            for(Lecturer lecturer : course.getAllLecturers()) {

                System.out.println(lecturer.getFirstname()+" "+lecturer.getLastname()+": "+lecturer.getStaffnumber());

            }

        }

        else {

            System.out.println("No lecturers have been assigned to the course.");

        }

    }

}