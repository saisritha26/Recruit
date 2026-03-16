package recruitflow;

public class Student {

    int studentId;
    String name;
    double cgpa;
    String skills;

    public Student(int studentId, String name, double cgpa, String skills) {

        this.studentId = studentId;
        this.name = name;
        this.cgpa = cgpa;
        this.skills = skills;
    }

    public void display() {

        System.out.println("ID: " + studentId +
                " Name: " + name +
                " CGPA: " + cgpa +
                " Skills: " + skills);
    }
}
