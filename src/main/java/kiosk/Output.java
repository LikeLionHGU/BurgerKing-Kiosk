package kiosk;

public class Output {


    public static void displayHome() {
        System.out.print("=====홈=====\n" +
                "\n" +
                "1. 햄버거\n" +
                "2. 사이드\n" +
                "3. 음료\n" +
                "4. 장바구니\n" +
                "5. 종료\n" +
                "\n");
    }

    public static void displayBurgerMenu() {
        System.out.print("=====햄버거 메뉴=====\n" +
                "\n" +
                "1. 와퍼 (6900원)\n" +
                "2. 큐브 스테이크 와퍼 (8900원)\n" +
                "3. 콰트로 치즈 와퍼 (7900원)\n" +
                "4. 몬스터 와퍼 (9300원)\n" +
                "5. 통새우 와퍼 (7900원)\n" +
                "6. 블랙바베큐 와퍼 (9300원)\n" +
                "\n");
    }

    public static void displaySideMenu() {
        System.out.print("=====사이드 메뉴=====\n" +
                "\n" +
                "1. 너겟킹 (2500원)\n" +
                "2. 해쉬 브라운 (1800원)\n" +
                "3. 치즈스틱 (1200원)\n" +
                "4. 어니언링 (2400원)\n" +
                "5. 바삭킹 (3000원)\n" +
                "6. 감자튀김 (2000원)\n" +
                "\n");
    }

    public static void displayDrinkMenu() {
        System.out.print("=====음료 메뉴=====\n" +
                "\n" +
                "1. 코카콜라 (2000원)\n" +
                "2. 코카콜라 제로 (2000원)\n" +
                "3. 펩시 (2000원)\n" +
                "4. 펩시 제로 (2000원)\n" +
                "5. 스프라이트 (2000원)\n" +
                "6. 스프라이트 제로 (2000원)\n" +
                "\n");
    }

    public static void displayCart(Cart cart) {
        System.out.println("===== 장바구니 =====\n");
        for (CartItem item : cart.getItems()) {
            System.out.println("- " + item.getMenu().getName() + " " + item.getQuantity() + "개");
        }
        System.out.print("\n" +
                "====================\n" +
                "1. 주문하기\n" +
                "2. 수량 조절하기\n" +
                "3. 삭제하기\n" +
                "\n");
        System.out.println("총 가격: " + cart.getTotalPrice() + "원\n");
    }

    public static void displayChangeQuantity(Cart cart) {
        System.out.println("===== 수량 조절하기 =====");
        System.out.println();
        System.out.println("현재 장바구니");
        int number = 1;
        for (CartItem item : cart.getItems()) {
            System.out.println(number + ". " + item.getMenu().getName() + " " + item.getQuantity() + "개");
            number++;
        }
        System.out.println();

    }

    public static void displayDelete(Cart cart) {
        System.out.println("===== 삭제하기 =====");
        System.out.println();
        System.out.println("현재 장바구니");
        int number = 1;
        for (CartItem item : cart.getItems()) {
            System.out.println(number + ". " + item.getMenu().getName() + " " + item.getQuantity() + "개");
            number++;
        }
        System.out.println();

    }
}
