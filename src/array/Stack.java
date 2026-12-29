package array;

import java.util.Scanner;

public class Stack {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];
        int top = -1;
        int choice;

        while (true) {

            System.out.println("\n1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:
                if (top == 4) {
                    System.out.println("Stack is Full");
                } else {
                    System.out.print("Enter the element: ");
                    int num = sc.nextInt();

                    top++;
                    arr[top] = num;

                    System.out.println("Element added");
                }
                break;

            case 2:
                if (top == -1) {
                    System.out.println("Stack is Empty");
                } else {
                    System.out.println("Removed: " + arr[top]);
                    top--;
                }
                break;

            case 3:
                if (top == -1) {
                    System.out.println("Stack is Empty");
                } else {
                    System.out.println("Top element: " + arr[top]);
                }
                break;

            case 4:
                System.out.println("Exit");
                return;

            default:
                System.out.println("Invalid choice");
            }
        }
    }
}