package chapter4;
import java.util.Scanner;

 class CircularQueues {



    static int[] queue;
    static int front = 0;
    static int rear = -1;
    static int count = 0;

    static boolean isEmpty() {
        return count == 0;
    }

    static boolean isFull() {
        return count == queue.length;
    }

    static void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }

        // check for duplicate
        for (int i = 0; i < count; i++) {
            if (queue[(front + i) % queue.length] == value) {
                System.out.println("Duplicate value");
                return;
            }
        }

        rear = (rear + 1) % queue.length;
        queue[rear] = value;
        count++;
    }

    static void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Removed: " + queue[front]);
        front = (front + 1) % queue.length;
        count--;
    }

    static void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.print(queue[(front + i) % queue.length] + " ");
        }
        System.out.println();
    }

    static void search(int value) {
        for (int i = 0; i < count; i++) {
            if (queue[(front + i) % queue.length] == value) {
                System.out.println("Element found");
                return;
            }
        }
        System.out.println("Element not found");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter capacity: ");
        int capacity = input.nextInt();
        queue = new int[capacity];

        int choice = 0;
        while (choice != 5) {
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Display");
            System.out.println("4. Search");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();

            if (choice == 1) {
                if (isFull()) {
                    System.out.println("Queue is full");
                } else {
                    while (!isFull()) {
                        System.out.print("Enter a value: ");
                        enqueue(input.nextInt());
                    }
                    display();
                }
            } else if (choice == 2) {
                dequeue();
            } else if (choice == 3) {
                display();
            } else if (choice == 4) {
                System.out.print("Enter value to search: ");
                search(input.nextInt());
            } else if (choice != 5) {
                System.out.println("Wrong choice");
            }
        }
    }
}