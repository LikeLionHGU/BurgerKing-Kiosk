package kiosk;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private static final int MAX_QUANTITY = 50;
    private final List<Menu> menus = new ArrayList<>();
    private final List<Integer> quantities = new ArrayList<>();

    public void add(Menu menu){
        for (int i = 0; i < menus.size(); i++) {
            if (menus.get(i).getName().equals(menu.getName())) {
                int newQuantity = quantities.get(i) + 1;
                validateQuantity(newQuantity);
                quantities.set(i, newQuantity);
                return;
            }
        }
        menus.add(menu);
        quantities.add(1);
    }

    public void changeQuantity(int number, int newQuantity){
        validateQuantity(newQuantity);
        quantities.set(number - 1, newQuantity);
    }

    public void remove(int number){
        menus.remove(number - 1);
        quantities.remove(number - 1);
    }

    public int getTotalPrice(){
        int total = 0;
        for (int i = 0; i < menus.size(); i++) {
            total = total + menus.get(i).getPrice() * quantities.get(i);
        }
        return total;
    }

    public List<Menu> getMenus(){
        return menus;
    }

    public List<Integer> getQuantities(){
        return quantities;
    }

    public int size(){
        return menus.size();
    }

    public boolean isEmpty(){
        return menus.isEmpty();
    }

    private void validateQuantity(int quantity){
        if (quantity < 1 || quantity > MAX_QUANTITY) {
            throw new IllegalArgumentException("수량은 1개부터 50개까지만 가능합니다.");
        }
    }
}