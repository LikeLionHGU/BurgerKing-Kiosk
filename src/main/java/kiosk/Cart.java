package kiosk;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    //list of items, that gets added, either that be burger drink or side,
    //later output will have a displayCart that iterates over the list in cart, and outputs correctky .
    //should have order, edit, and delete
    private final List<CartItem> items = new ArrayList<>(); //list of cart items.

    public void add(Menu menu) {
        for (CartItem item : items) {
            if (item.getMenu() == menu) { //if matches
                item.setQuantity(item.getQuantity() + 1); //add w
                return;
            }
        }
        items.add(new CartItem(menu));  // if not exist add as new,
    }



    public void remove(int number) {
        items.remove(getItem(number));
    }

    public List<CartItem> getItems() {
        return items;
    }

    public int getTotalPrice() {
        int total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }



    // number is what the user sees on screen, so it starts at 1
    private CartItem getItem(int number) {
        if (number < 1 || number > items.size()) {
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }
        return items.get(number - 1);
    }

    public void changeQuantity(int number, int quantity) {
        getItem(number).setQuantity(quantity);
    }
}
