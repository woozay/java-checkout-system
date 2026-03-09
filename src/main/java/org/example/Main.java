package org.example;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        String result = Main.checkout(args);
        System.out.println(result);
    }

    public static String checkout(String[] args) {
        if (args == null || args.length != 1) {
            throw new IllegalArgumentException("Unknown items provided. Example usage: Apple,Apple,Orange,Apple");
        }

        String[] fruits = args[0].split(",");

        long apples = 0;
        long oranges = 0;

        for (String raw : fruits) {
            String item = raw.trim().toLowerCase();
            switch (item) {
                case "apple" -> apples++;
                case "orange" -> oranges++;
                default -> throw new IllegalArgumentException("Unknown item: " + raw.trim());
            }
        }

        double total = appleCost(apples) + orangeCost(oranges);

        return "£%.2f".formatted(total);
    }


    private static double appleCost(long count) {
        long payable = count / 2 + count % 2; // BOGOF
        return payable * 0.60;
    }

    private static double orangeCost(long count) {
        long payable = (count / 3) * 2 + (count % 3); // 3 for 2
        return payable * 0.25;
    }
}