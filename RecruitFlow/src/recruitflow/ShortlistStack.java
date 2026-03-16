package recruitflow;
public class ShortlistStack {

    Student stack[];
    int top;
    int size;

    public ShortlistStack(int size) {

        this.size = size;
        stack = new Student[size];
        top = -1;
    }

    public void push(Student s) {

        if (top == size - 1) {
            System.out.println("Stack Overflow");
            return;
        }

        top++;
        stack[top] = s;

        System.out.println(s.name + " shortlisted.");
    }

    public void pop() {

        if (top == -1) {
            System.out.println("Nothing to undo.");
            return;
        }

        Student s = stack[top];
        System.out.println("Undo shortlist: " + s.name);
        top--;
    }
}
