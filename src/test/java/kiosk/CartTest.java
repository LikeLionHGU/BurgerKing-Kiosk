package kiosk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CartTest {

    private Cart cart;

    @BeforeEach
    public void setUp() {
        cart = new Cart();
        cart.add(Burger.WHOPPER);
        cart.add(Drink.COCA_COLA);
    }

    @DisplayName("New Items added")
    @Test
    public void testAddNewMenu() {
        //when
        cart.add(Side.FRENCH_FRIES);
        //then
        assertEquals(3, cart.getItems().size());
        assertEquals(1, cart.getItems().get(2).getQuantity());
    }

    @DisplayName("Only increases quantity if item already exists")
    @Test
    public void testAddExistingMenu() {
        //when
        cart.add(Burger.WHOPPER);
        //then
        assertEquals(2, cart.getItems().size());
        assertEquals(2, cart.getItems().get(0).getQuantity());
    }

    @DisplayName("Over 50 added into cart")
    @Test
    public void testAddOverMaxQuantity() {
        //when
        cart.changeQuantity(1, 50);
        //then
        assertThrows(IllegalArgumentException.class, () -> {
            cart.add(Burger.WHOPPER);
        });
    }

    @DisplayName("Quantity change between 1-50")
    @Test
    public void testChangeQuantityInRange() {
        cart.changeQuantity(1, 1);
        assertEquals(1, cart.getItems().get(0).getQuantity());

        cart.changeQuantity(1, 25);
        assertEquals(25, cart.getItems().get(0).getQuantity());

        cart.changeQuantity(1, 50);
        assertEquals(50, cart.getItems().get(0).getQuantity());
    }

    @DisplayName("Quantity less than 1 ")
    @Test
    public void testChangeQuantityBelowMin() {
        assertThrows(IllegalArgumentException.class, () -> {
            cart.changeQuantity(1, 0);
        });
    }

    @DisplayName("Quantity more than 50")
    @Test
    public void testChangeQuantityAboveMax() {
        assertThrows(IllegalArgumentException.class, () -> {
            cart.changeQuantity(1, 51);
        });
    }

    @DisplayName("Delete only selected")
    @Test
    public void testRemove() {
        //when
        cart.remove(1);
        //then
        assertEquals(1, cart.getItems().size());
        assertEquals(Drink.COCA_COLA, cart.getItems().get(0).getMenu());
    }

    @DisplayName("Delete number not in cart")
    @Test
    public void testRemoveInvalidNumber() {
        assertThrows(IllegalArgumentException.class, () -> {
            cart.remove(0);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            cart.remove(3);
        });
    }

    @DisplayName("총 가격은 가격과 수량을 곱한 값의 합이다")
    @Test
    public void testGetTotalPrice() {
        //when
        cart.changeQuantity(1, 2);
        //then
        assertEquals(15800, cart.getTotalPrice());
    }


    @AfterEach
    public void tearDown() {
        cart = null;
    }
}
