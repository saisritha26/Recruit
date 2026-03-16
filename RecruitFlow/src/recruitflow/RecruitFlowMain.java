package recruitflow;

import java.util.Scanner;

public class RecruitFlowMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PlacementSystem system = new PlacementSystem();

        int choice;

        do {

        	System.out.println("\n--- RecruitFlow Menu ---");
        	System.out.println("1 Add Student");
        	System.out.println("2 Add Company");
        	System.out.println("3 Apply for Drive");
        	System.out.println("4 Show Students");
        	System.out.println("5 Sort Students by CGPA");
        	System.out.println("6 Shortlist Students for Company");
        	System.out.println("0 Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Skills: ");
                    String skills = sc.nextLine();

                    Student s = new Student(sid, name, cgpa, skills);
                    system.addStudent(s);

                    break;

                case 2:

                    System.out.print("Enter Company ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Company Name: ");
                    String cname = sc.nextLine();

                    System.out.print("Enter Minimum CGPA: ");
                    double min = sc.nextDouble();

                    CompanyDrive c = new CompanyDrive(cid, cname, min);
                    system.addCompany(c);

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int st = sc.nextInt();

                    System.out.print("Enter Company ID: ");
                    int comp = sc.nextInt();

                    system.applyDrive(st, comp);

                    break;

                case 4:

                    system.showStudents();
                    break;

                case 5:

                    system.sortStudentsByCGPA();
                    break;
                    
                case 6:

                    System.out.print("Enter Company ID: ");
                    int companyId = sc.nextInt();

                    system.shortlistStudents(companyId);

                    break;
    
            }

        } while (choice != 0);

        sc.close();
    }
}
