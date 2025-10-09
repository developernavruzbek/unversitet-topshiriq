package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Son kiriting (10-likda): ");
        int number = scanner.nextInt();

        System.out.print("Qaysi tizimga o'tkazmoqchisiz? (2, 8 yoki 16): ");
        int base = scanner.nextInt();

        StringBuilder result = new StringBuilder();
        int temp = number;

        while (temp > 0) {
            int qoldiq = temp % base;

            if (qoldiq >= 10) {
                char harf = (char) ('A' + (qoldiq - 10));
                result.insert(0, harf);
            } else {
                result.insert(0, qoldiq);
            }
            temp /= base;
        }

        System.out.println(number + " sonining " + base + "-likdagi ko‘rinishi: " + result);

    }
}