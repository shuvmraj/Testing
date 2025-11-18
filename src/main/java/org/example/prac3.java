package org.example;
import java.util.Scanner;
public class prac3 {
    public int add(int num1, int num2) {
        return num1 + num2;
    }
    public int multiply(int num1, int num2) {
        return num1 * num2;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        prac3 calculator = new prac3();
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();
        System.out.println("Addition: " + calculator.add(num1, num2));
        System.out.println("Multiplication: " + calculator.multiply(num1,
                num2));
        scanner.close();
    }
}
