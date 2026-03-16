package recruitflow;
public class PriorityCompanyQueue {

    String companies[] = new String[20];
    int count = 0;

    public void addCompany(String name) {

        companies[count] = name;
        count++;

        System.out.println(name + " added to priority list.");
    }

    public void showNextCompany() {

        if (count == 0) {
            System.out.println("No companies.");
            return;
        }

        System.out.println("Next company: " + companies[0]);
    }
}
