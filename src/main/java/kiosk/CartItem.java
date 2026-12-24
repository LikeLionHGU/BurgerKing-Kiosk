package kiosk;

public class CartItem {
    private static final int MIN_QUANTITY = 1;
    private static final int MAX_QUANTITY = 50;

    private final Menu menu;
    private int quantity = 1; //start at one

    public CartItem(Menu menu) {
        this.menu = menu;
    }

    public Menu getMenu() {
        return menu;
    }

    public int getQuantity() {

        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < MIN_QUANTITY || quantity > MAX_QUANTITY) { //between 1 50
            throw new IllegalArgumentException("More than 1 less than 50");
        } else this.quantity = quantity; //if not setter applied

    }

    public int getTotalPrice() {
        return menu.getPrice() * quantity;
    }
}
