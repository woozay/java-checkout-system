package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    @Test
    void shouldCalculateItemsCorrectly() {
        String[] items = {"Apple,Apple,Orange,Apple"};

        String total = Main.checkout(items);

        assertEquals("£1.45", total);
    }

    @Test
    void shouldCalculateItemsCorrectlyIfThereAreSpaces() {
        String[] items = {"Apple, Apple, Orange"};

        String total = Main.checkout(items);

        assertEquals("£0.85", total);
    }

    @Test
    void shouldCalculateOnlyApplesBOGOF() {
        String[] items = {"Apple, Apple, Apple, Apple"};

        String total = Main.checkout(items);

        assertEquals("£1.20", total);
    }

    @Test
    void shouldCalculateOnlyOranges3For2() {
        String[] items = {"Orange, Orange, Orange"};

        String total = Main.checkout(items);

        assertEquals("£0.50", total);
    }

    @Test
    void shouldThrowIfMoreThanOneItemInTheArray() {
        String[] items = {"Orange, Orange", "Orange"};

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> Main.checkout(items));

        assertEquals("Unknown items provided. Example usage: Apple,Apple,Orange,Apple", exception.getMessage());
    }

    @Test
    void shouldThrowForEmptyBasket() {
        String[] items = {};

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> Main.checkout(items));

        assertEquals("Unknown items provided. Example usage: Apple,Apple,Orange,Apple", exception.getMessage());
    }

    @Test
    void shouldThrowForUnknownItem() {
        String[] items = {"Banana"};

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> Main.checkout(items));

        assertEquals("Unknown item: Banana", exception.getMessage());
    }

    @Test
    void shouldThrowForNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> Main.checkout(null));

        assertEquals("Unknown items provided. Example usage: Apple,Apple,Orange,Apple", exception.getMessage());
    }

}