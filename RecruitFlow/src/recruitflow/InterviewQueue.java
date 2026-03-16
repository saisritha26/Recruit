package recruitflow;
public class InterviewQueue {

    Student queue[];
    int front;
    int rear;
    int size;

    public InterviewQueue(int size) {
        this.size = size;
        queue = new Student[size];
        front = -1;
        rear = -1;
    }

    public void enqueue(Student s) {

        if (rear == size - 1) {
            System.out.println("Queue Full");
            return;
        }

        if (front == -1)
            front = 0;

        rear++;
        queue[rear] = s;

        System.out.println(s.name + " added to interview queue.");
    }

    public void dequeue() {

        if (front == -1 || front > rear) {
            System.out.println("Queue Empty");
            return;
        }

        Student s = queue[front];
        System.out.println("Interviewing: " + s.name);
        front++;
    }
}
