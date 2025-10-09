package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Son kiriting (10 lik): ");
        int number = scanner.nextInt();
        if (number == 0) {
            System.out.println("2 lik sanoq sistemasida: 0");
            return;
        }
        int n = number;
        StringBuilder binary = new StringBuilder();

        while (n > 0) {
            int remainder = n % 2;
            binary.append(remainder);
            n = n / 2;
        }
        binary.reverse();

        System.out.println(number + " ning 2 lik sanoq sistemasidagi ko‘rinishi: " + binary);

    }
}