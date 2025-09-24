import java.util.*;

interface DatabaseOperations {
    void addStudent(Student student);
    void updateStudent(int id, Student updatedStudent);
    void deleteStudent(int id);
    void viewStudents();
}

class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Student extends Person {
    private int id;
    private String course;
    private double marks;

    public Student(int id, String name, int age, String course, double marks) {
        super(name, age);
        this.id = id;
        this.course = course;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getCourse() { return course; }
    public double getMarks() { return marks; }
    public void setCourse(String course) { this.course = course; }
    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public void display() {
        super.display();
        System.out.println("ID: " + id + ", Course: " + course + ", Marks: " + marks);
    }

    public void display(boolean showResult) {
        display();
        if (showResult) {
            System.out.println("Result: " + (marks >= 50 ? "Pass" : "Fail"));
        }
    }
}

class Teacher extends Person {
    private String subject;

    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Subject: " + subject);
    }
}

class StudentDatabase implements DatabaseOperations {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully.");
    }

    public void updateStudent(int id, Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.set(i, updatedStudent);
                System.out.println("Student updated successfully.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void deleteStudent(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.remove(i);
                System.out.println("Student deleted successfully.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
        } else {
            for (Student student : students) {
                student.display(true);
                System.out.println("-----------------");
            }
        }
    }
}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
