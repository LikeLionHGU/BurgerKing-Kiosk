package kiosk;

import java.util.ArrayList;

public class OutputView {

    public static void printHome() {
        System.out.println();
        System.out.println("=====홈=====");
        System.out.println();
        System.out.println("1. 햄버거");
        System.out.println("2. 사이드");
        System.out.println("3. 음료");
        System.out.println("4. 장바구니");
        System.out.println("5. 종료");
        System.out.println();
    }

    public static void printMenus(String category, ArrayList<Menu> menus) {
        System.out.println();
        System.out.println("=====" + category + " 메뉴=====");
        System.out.println();
        for (int i = 0; i < menus.size(); i++) {
            Menu menu = menus.get(i);
            System.out.println((i + 1) + ". " + menu.getName() + " (" + menu.getPrice() + "원)");
        }
        System.out.println();
    }

    public static void printAddComplete(Menu menu) {
        System.out.println(menu.getName() + "을(를) 장바구니에 담았습니다.");
    }

    public static void printCart(Cart cart) {
        System.out.println();
        System.out.println("===== 장바구니 =====");
        System.out.println();
        if (cart.isEmpty()) {
            System.out.println("장바구니가 비어 있습니다.");
        }
        for (CartItem item : cart.getItems()) {
            System.out.println("- " + item.getMenu().getName() + " " + item.getQuantity() + "개");
        }
        System.out.println();
        System.out.println("====================");
        System.out.println("1. 주문하기");
        System.out.println("2. 수량 조절하기");
        System.out.println("3. 삭제하기");
        System.out.println();
        System.out.println("총 가격: " + cart.getTotalPrice() + "원");
        System.out.println();
    }

    // 수량 조절하기, 삭제하기 화면에서 번호 붙은 장바구니 목록
    public static void printNumberedCart(String title, Cart cart) {
        System.out.println();
        System.out.println("===== " + title + " =====");
        System.out.println();
        System.out.println("현재 장바구니");
        System.out.println();
        ArrayList<CartItem> items = cart.getItems();
        for (int i = 0; i < items.size(); i++) {
            CartItem item = items.get(i);
            System.out.println((i + 1) + ". " + item.getMenu().getName() + " " + item.getQuantity() + "개");
        }
        System.out.println();
    }

    public static void printEmptyCart() {
        System.out.println("장바구니가 비어 있습니다.");
    }

    public static void printQuantityChanged() {
        System.out.println("수량이 변경되었습니다.");
    }

    public static void printDeleted() {
        System.out.println("삭제되었습니다.");
    }

    public static void printOrderComplete(Cart cart) {
        System.out.println("주문이 완료되었습니다. 결제 금액: " + cart.getTotalPrice() + "원");
    }

    public static void printExit() {
        System.out.println("이용해 주셔서 감사합니다.");
    }
}