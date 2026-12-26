package kiosk;

import java.util.List;

public class Output {
    public static void printHome(){
        System.out.println("=====홈=====");
        System.out.println();
        System.out.println("1. 햄버거");
        System.out.println("2. 사이드");
        System.out.println("3. 음료");
        System.out.println("4. 장바구니");
        System.out.println("5. 종료");
        System.out.println();
    }

    public static void printMenu(String title, List<Menu> menus){
        System.out.println("=====" + title + " 메뉴=====");
        System.out.println();
        for (int i = 0; i < menus.size(); i++) {
            Menu menu = menus.get(i);
            int number = i + 1;
            System.out.println(number + ". " + menu.getName() + " (" + menu.getPrice() + "원)");
        }
        System.out.println();
    }

    public static void printCart(Cart cart){
        System.out.println("===== 장바구니 =====");
        System.out.println();
        List<Menu> menus = cart.getMenus();
        List<Integer> quantities = cart.getQuantities();
        for (int i = 0; i < menus.size(); i++) {
            System.out.println("- " + menus.get(i).getName() + " " + quantities.get(i) + "개");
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

    // 수량 조절하기, 삭제하기 화면에서 번호를 붙여 장바구니를 보여 준다
    public static void printNumberedCart(String title, Cart cart){
        System.out.println("===== " + title + " =====");
        System.out.println();
        System.out.println("현재 장바구니");
        System.out.println();
        List<Menu> menus = cart.getMenus();
        List<Integer> quantities = cart.getQuantities();
        for (int i = 0; i < menus.size(); i++) {
            int number = i + 1;
            System.out.println(number + ". " + menus.get(i).getName() + " " + quantities.get(i) + "개");
        }
        System.out.println();
    }

    public static void printMessage(String message){
        System.out.println(message);
        System.out.println();
    }
}