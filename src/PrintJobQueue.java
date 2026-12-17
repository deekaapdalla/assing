
import java.util.Scanner;

class PrintJobQueue {

    private String[] queue;
    private int front;
    private int count;

    public PrintJobQueue() {
        queue = new String[4];
        front = 0;
        count = 0;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == queue.length;
    }

    public void expandCapacity() {
        String[] newQueue = new String[queue.length * 2];

        for (int i = 0; i < count; i++) {
            newQueue[i] = queue[(front + i) % queue.length];
        }

        queue = newQueue;
        front = 0;

        System.out.println("Queue capacity expanded!");
    }

    public void enqueue(String job) {
        if (isFull()) {
            expandCapacity();
        }

        int rear = (front + count) % queue.length;
        queue[rear] = job;
        count++;

        System.out.println("Print job added successfully!");
    }

    public String dequeue() {
        if (isEmpty()) {
            return "Queue is empty!";
        }

        String job = queue[front];
        queue[front] = null;

        front = (front + 1) % queue.length;
        count--;

        if (isEmpty()) {
            front = 0;
        }

        return job;
    }

    public void displayAll() {
        if (isEmpty()) {
            System.out.println("No print jobs available.");
            return;
        }

        System.out.println("\n--- PRINT JOBS (FIFO) ---");

        for (int i = 0; i < count; i++) {
            System.out.println(
                    queue[(front + i) % queue.length]
            );
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        PrintJobQueue printer = new PrintJobQueue();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   PRINT JOB QUEUE MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add Print Job (Enqueue)");
            System.out.println("2. Print Next Job (Dequeue)");
            System.out.println("3. Display All Jobs");
            System.out.println("4. Check Queue Size");
            System.out.println("5. Check if Queue is Empty");
            System.out.println("6. Check if Queue is Full");
            System.out.println("7. Expand Capacity");
            System.out.println("0. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Job ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Document Name: ");
                    String document = input.nextLine();

                    System.out.print("Enter Number of Pages: ");
                    int pages = input.nextInt();
                    input.nextLine();

                    if (pages <= 0) {
                        System.out.println("Pages must be positive!");
                    } else {
                        String job = id + " | " + name +
                                " | " + document +
                                " | " + pages + " pages";

                        printer.enqueue(job);
                    }
                    break;

                case 2:
                    System.out.println("\nPrinting Job:");
                    System.out.println(printer.dequeue());
                    break;

                case 3:
                    printer.displayAll();
                    break;

                case 4:
                    System.out.println("Queue Size: " +
                            printer.size());
                    break;

                case 5:
                    System.out.println("Is Empty: " +
                            printer.isEmpty());
                    break;

                case 6:
                    System.out.println("Is Full: " +
                            printer.isFull());
                    break;

                case 7:
                    printer.expandCapacity();
                    break;

                case 0:
                    System.out.println("Program Terminated.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

        input.close();
    }
}
