package com.sqelab.lab05;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShoppingCartTest {

    private static final double DELTA = 0.001;
    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart(); // a new empty cart for every test
    }

    // ---------- REQ-1: addItem ----------
    @Test
    @DisplayName("REQ-1: adding one item puts it in the cart")
    void addItemAddsOneItem() {
        cart.addItem("Pen", 50, 2);
        assertAll("cart after adding one item",
                () -> assertEquals(2, cart.getItemCount()),
                () -> assertEquals(100.0, cart.getTotal(), DELTA));
    }

    @Test
    @DisplayName("REQ-1: adding the same name again increases the quantity")
    void addingSameItemIncreasesQuantity() {
        cart.addItem("Pen", 50, 2);
        cart.addItem("Pen", 50, 3);
        assertAll("same item added twice",
                () -> assertEquals(5, cart.getItemCount()),
                () -> assertEquals(250.0, cart.getTotal(), DELTA));
    }

    // ---------- REQ-2: invalid input ----------
    @ParameterizedTest(name = "price {0} is rejected")
    @ValueSource(doubles = {0, -10})
    void invalidPriceThrowsException(double price) {
        assertThrows(IllegalArgumentException.class,
                () -> cart.addItem("Pen", price, 1));
    }

    @ParameterizedTest(name = "quantity {0} is rejected")
    @ValueSource(ints = {0, -1})
    void invalidQuantityThrowsException(int quantity) {
        assertThrows(IllegalArgumentException.class,
                () -> cart.addItem("Pen", 50, quantity));
    }

    @Test
    void emptyNameThrowsException() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> cart.addItem("", 50, 1));
        assertEquals("Name must not be empty", e.getMessage());
    }

    // ---------- REQ-3: getTotal ----------
    @Test
    void emptyCartHasZeroTotalAndZeroItems() {
        assertAll("empty cart",
                () -> assertEquals(0.0, cart.getTotal(), DELTA),
                () -> assertEquals(0, cart.getItemCount()));
    }

    @Test
    @DisplayName("REQ-3: total is the sum of price x quantity")
    void totalIsSumOfPriceTimesQuantity() {
        cart.addItem("Book", 500, 2);   // 1000
        cart.addItem("Pen", 100, 3);    // 300
        assertEquals(1300.0, cart.getTotal(), DELTA);
    }

    // ---------- REQ-4: applyDiscount ----------
    @ParameterizedTest(name = "discount {0}% on Rs. 1000 gives Rs. {1}")
    @CsvSource({
            "0, 1000",
            "1, 990",
            "10, 900",
            "49, 510",
            "50, 500"
    })
    void validDiscountReducesTotal(int percent, double expectedTotal) {
        cart.addItem("Book", 500, 2);   // total 1000
        cart.applyDiscount(percent);
        assertEquals(expectedTotal, cart.getTotal(), DELTA);
    }

    @ParameterizedTest(name = "discount {0}% is rejected")
    @ValueSource(ints = {-1, 51, 100})
    void invalidDiscountThrowsException(int percent) {
        assertThrows(IllegalArgumentException.class,
                () -> cart.applyDiscount(percent));
    }

    // ---------- REQ-5: removeItem ----------
    @Test
    void removeExistingItemReturnsTrueAndRemovesIt() {
        cart.addItem("Pen", 50, 2);
        cart.addItem("Book", 500, 1);
        assertAll("after removing Pen",
                () -> assertTrue(cart.removeItem("Pen")),
                () -> assertEquals(1, cart.getItemCount()),
                () -> assertEquals(500.0, cart.getTotal(), DELTA));
    }

    @Test
    void removeMissingItemReturnsFalse() {
        cart.addItem("Pen", 50, 2);
        assertFalse(cart.removeItem("Laptop"));
        assertEquals(2, cart.getItemCount());
    }

    // ---------- REQ-6: getItemCount ----------
    @Test
    @DisplayName("REQ-6: item count is the total quantity of all items")
    void itemCountIsTotalQuantity() {
        cart.addItem("Pen", 50, 2);
        cart.addItem("Book", 500, 1);
        cart.addItem("Bag", 1500, 4);
        assertEquals(7, cart.getItemCount());
    }
}
