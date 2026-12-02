package org.example;

import java.util.Scanner;

public class Main
{
    public static void main( String[] args )
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter day: ");
        int dayNumber = scanner.nextInt();

        System.out.print("Enter part (1 or 2): ");
        int part = scanner.nextInt();

        DayTemplate day = DaysFactory.getDay(dayNumber);

        switch (part) {
            case 1 -> day.part1();
            case 2 -> day.part2();
            default -> throw new IllegalArgumentException("Invalid part");
        }
    }
}
