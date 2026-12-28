package kiosk;

public class CartItem {
    private static final int MAX_QUANTITY = 50;

    private Menu menu;
    private int quantity;

    public CartItem(Menu menu, int quantity) {
        validateQuantity(quantity);
        this.menu = menu;
        this.quantity = quantity;
    }

    public Menu getMenu() {
        return menu;
    }

    public int getQuantity() {
        return quantity;
    }

    // 같은 메뉴를 또 담을 때 1개 늘린다
    public void increaseQuantity() {
        validateQuantity(quantity + 1);
        quantity++;
    }

    // 수량 조절하기에서 원하는 수량으로 바꾼다
    public void changeQuantity(int newQuantity) {
        validateQuantity(newQuantity);
        quantity = newQuantity;
    }

    public int getTotalPrice() {
        return menu.getPrice() * quantity;
    }

    private void validateQuantity(int quantity) {
        if (quantity < 1 || quantity > MAX_QUANTITY) {
            throw new IllegalArgumentException("수량은 1개 이상 50개 이하만 가능합니다.");
        }
    }
}