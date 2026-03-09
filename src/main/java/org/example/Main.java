package org.example;

import java.util.Arrays;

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

        double total = Arrays.stream(fruits)
                .map(String::trim)
                .mapToDouble(Main::priceOf)
                .sum();

        return "£%.2f".formatted(total);
    }


    private static double priceOf(String item) {
        return switch (item.toLowerCase()) {
            case "apple" -> 0.60;
            case "orange" -> 0.25;
            default -> throw new IllegalArgumentException("Unknown item: " + item);
        };
    }
}