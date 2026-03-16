package recruitflow;

public class CompanyDrive {

    int companyId;
    String companyName;
    double minCGPA;

    public CompanyDrive(int companyId, String companyName, double minCGPA) {

        this.companyId = companyId;
        this.companyName = companyName;
        this.minCGPA = minCGPA;
    }

    public void display() {

        System.out.println("Company ID: " + companyId +
                " Company: " + companyName +
                " Minimum CGPA Required: " + minCGPA);
    }
}
