package OOP.example.Generics.video125;

import java.util.ArrayList;
import java.util.List;

public class Main {

    //Với super là các gia tri = no hoac con cua no
    public static void addStudents(List<? super Student> list) {
//        list.add(new Person("LaiHoangVu"));
        list.add(new Student("Student1", "S001"));
        list.add(new graduateStudent("GraduateStudent1", "GS001", "Thesis on AI"));
    }

    //Cha cua no hoac chinh no
    public static void main(String[] args) {
        List<Person> personList = new ArrayList<>();
        personList.add(new Person("Person1"));

        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student("Student2", "S002"));

        List<graduateStudent> graduateStudentList = new ArrayList<>();
        graduateStudentList.add(new graduateStudent("GraduateStudent2", "GS002", "Thesis on ML"));

        System.out.println("--- Adding to personList ---");
        addStudents(personList);
        System.out.println(personList);

        System.out.println("\n--- Adding to studentList ---");
        addStudents(studentList);
        System.out.println(studentList);
    }
}
