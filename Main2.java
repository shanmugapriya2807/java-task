
import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Main2 {

    Node head = null;
    void insertBegin(int data) {

        Node newNode = new Node(data);

        newNode.next = head;
        head = newNode;

        System.out.println("Student Registered Successfully");
    }
    void insertEnd(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Student Registered Successfully");
    }

   
    void delete(int data) {

        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }

        if (head.data == data) {
            head = head.next;
            System.out.println("Registration Cancelled Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.data != data) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Registration ID Not Found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Registration Cancelled Successfully");
        }
    }

   
    void search(int data) {

        Node temp = head;

        while (temp != null) {

            if (temp.data == data) {
                System.out.println("Registration ID " + data + " Found");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Registration ID Not Found");
    }

    void display() {

        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }

        Node temp = head;

        System.out.println("Registered Students:");

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Main obj = new Main();

        int choice, id;

        while (true) {

            System.out.println("\n1. Register at Beginning");
            System.out.println("2. Register at End");
            System.out.println("3. Cancel Registration");
            System.out.println("4. Search Registration");
            System.out.println("5. Display Registrations");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    obj.insertBegin(id);
                    break;

                case 2:
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    obj.insertEnd(id);
                    break;

                case 3:
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    obj.delete(id);
                    break;

                case 4:
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    obj.search(id);
                    break;

                case 5:
                    obj.display();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
