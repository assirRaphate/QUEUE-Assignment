
import java.util.Scanner;



    static class CircularQueue<T> {

        private T[] queue;
        private int capacity;
        private int front = 0;
        private int rear = 0;
        private int count = 0;

        // Constructor
        CircularQueue(int size) {
            capacity = size;
            queue = (T[]) new Object[capacity];
        }

        // Check if queue is empty
        boolean isEmpty() {
            return count == 0;
        }

        // Check if queue is full
        boolean isFull() {
            return count == capacity;
        }

        // Search for specific element
        boolean search(T value) {

            int i = front;
            int checked = 0;

            while (checked < count) {

                if (queue[i].equals(value)) {
                    return true;
                }

                i = (i + 1) % capacity;
                checked++;
            }

            return false;
        }

        // Insert element into queue
        void enqueue(T value) {

            if (isFull()) {
                System.out.println("Queue is full!");
                return;
            }

            if (search(value)) {
                System.out.println("Duplicate value!");
                return;
            }

            queue[rear] = value;
            rear = (rear + 1) % capacity;
            count++;

            System.out.println("Element inserted successfully.");
        }

        // Deleting element from queue
        void dequeue() {

            if (isEmpty()) {
                System.out.println("Queue is empty!");
                return;
            }

            T removed = queue[front];

            queue[front] = null;
            front = (front + 1) % capacity;
            count--;

            System.out.println("Deleted element: " + removed);
        }

        // Display queue
        void display() {

            if (isEmpty()) {
                System.out.println("Queue is empty!");
                return;
            }

            int i = front;
            int checked = 0;

            System.out.print("Queue contents: ");

            while (checked < count) {

                System.out.print(queue[i] + " ");

                i = (i + 1) % capacity;
                checked++;
            }

            System.out.println();
        }
    }

    // Main method
    public static void main() {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter queue capacity: ");
        int size = input.nextInt();

        if (size <= 0) {
            System.out.println("Invalid capacity!");
            input.close();
            return;
        }

        CircularQueue<Integer> cq =
                new CircularQueue<>(size);

        int choice = 0;

        while (choice != 5) {

            System.out.println(" CIRCULAR QUEUE");
            System.out.println("1. Insert Element");
            System.out.println("2. Delete Element");
            System.out.println("3. Display Queue");
            System.out.println("4. Search Element");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter element: ");
                    int value = input.nextInt();
                    cq.enqueue(value);
                    break;

                case 2:
                    cq.dequeue();
                    break;

                case 3:
                    cq.display();
                    break;

                case 4:
                    System.out.print("Enter element to search: ");
                    int key = input.nextInt();

                    if (cq.search(key)) {
                        System.out.println("Element found!");
                    } else {
                        System.out.println("Element not found!");
                    }
                    break;

                case 5:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }


    }

