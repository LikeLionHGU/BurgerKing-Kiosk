package kiosk;

import java.util.ArrayList;

public class Cart {
    private ArrayList<CartItem> items = new ArrayList<>();

    // 이미 담긴 메뉴면 수량을 늘리고, 없으면 새 줄로 추가한다
    public void add(Menu menu) {
        for (CartItem item : items) {
            if (item.getMenu().getName().equals(menu.getName())) {
                item.increaseQuantity();
                return;
            }
        }
        items.add(new CartItem(menu, 1));
    }

    public void changeQuantity(int index, int quantity) {
        items.get(index).changeQuantity(quantity);
    }

    public void remove(int index) {
        items.remove(index);
    }

    public int getTotalPrice() {
        int total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public ArrayList<CartItem> getItems() {
        return items;
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}