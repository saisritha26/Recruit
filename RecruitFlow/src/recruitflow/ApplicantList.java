package recruitflow;
public class ApplicantList {

    // Node class inside ApplicantList
    class ApplicantNode {

        Student student;
        ApplicantNode next;

        public ApplicantNode(Student student) {
            this.student = student;
            this.next = null;
        }
    }

    ApplicantNode head = null;

    // Add applicant to linked list
    public void addApplicant(Student s) {

        ApplicantNode newNode = new ApplicantNode(s);

        if (head == null) {
            head = newNode;
        } else {

            ApplicantNode temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println(s.name + " added to applicant list.");
    }

    // Display applicants
    public void displayApplicants() {

        ApplicantNode temp = head;

        if (temp == null) {
            System.out.println("No applicants.");
            return;
        }

        while (temp != null) {

            temp.student.display();
            temp = temp.next;
        }
    }
}
