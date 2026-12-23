package kiosk;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ShoppingCartTest {

    @Test
    void 총가격은_가격과_수량을_곱해서_더한다() {
        ShoppingCart shoppingCart = new ShoppingCart();

        shoppingCart.add(1, 1); // 와퍼 6900
        shoppingCart.add(1, 1); // 와퍼 6900
        shoppingCart.add(3, 1); // 코카콜라 2000

        assertEquals(15800, shoppingCart.totalCost());
    }
}
