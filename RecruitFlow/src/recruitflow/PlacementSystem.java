package recruitflow;

public class PlacementSystem {

    Student students[] = new Student[100];
    CompanyDrive companies[] = new CompanyDrive[50];

    int studentSize = 100;
    int companySize = 50;

    // Hash Function
    private int hash(int id, int size) {
        return id % size;
    }

    // Add Student
    public void addStudent(Student s) {

        int index = hash(s.studentId, studentSize);
        students[index] = s;

        System.out.println("Student added: " + s.name);
    }

    // Add Company
    public void addCompany(CompanyDrive c) {

        int index = hash(c.companyId, companySize);
        companies[index] = c;

        System.out.println("Company added: " + c.companyName);
    }

    // Get Student
    public Student getStudent(int studentId) {

        int index = hash(studentId, studentSize);
        return students[index];
    }

    // Get Company
    public CompanyDrive getCompany(int companyId) {

        int index = hash(companyId, companySize);
        return companies[index];
    }

    // Apply for Drive with CGPA Check
    public void applyDrive(int studentId, int companyId) {

        Student s = getStudent(studentId);
        CompanyDrive c = getCompany(companyId);

        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        if (c == null) {
            System.out.println("Company not found.");
            return;
        }

        if (s.cgpa >= c.minCGPA) {
            System.out.println(s.name + " successfully applied for " + c.companyName);
        } else {
            System.out.println("Application rejected. CGPA not eligible for this company.");
        }
    }

    // Show Students
    public void showStudents() {

        for (int i = 0; i < studentSize; i++) {

            if (students[i] != null) {
                students[i].display();
            }
        }
    }

    // Sorting Students by CGPA
    public void sortStudentsByCGPA() {

        for (int i = 0; i < studentSize - 1; i++) {

            for (int j = 0; j < studentSize - i - 1; j++) {

                if (students[j] != null && students[j + 1] != null) {

                    if (students[j].cgpa < students[j + 1].cgpa) {

                        Student temp = students[j];
                        students[j] = students[j + 1];
                        students[j + 1] = temp;

                    }
                }
            }
        }

        System.out.println("\nStudents sorted by CGPA:\n");

        for (int i = 0; i < studentSize; i++) {

            if (students[i] != null) {
                students[i].display();
            }
        }
    }
    public void shortlistStudents(int companyId) {

        CompanyDrive c = getCompany(companyId);

        if (c == null) {
            System.out.println("Company not found.");
            return;
        }

        System.out.println("\nShortlisted Students for " + c.companyName + ":\n");

        boolean found = false;

        for (int i = 0; i < studentSize; i++) {

            if (students[i] != null) {

                if (students[i].cgpa >= c.minCGPA) {

                    students[i].display();
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No students meet the CGPA requirement.");
        }
    }

}
