package kiosk;

public class PrintMenu {
    public PrintMenu() {
    }

    // 홈화면 메뉴 출력하기
    public void homeMenu(){
        System.out.print(
                "=====홈=====\n" +
                "\n" +
                "1. 햄버거\n" +
                "2. 사이드\n" +
                "3. 음료\n" +
                "4. 장바구니\n" +
                "5. 종료\n" +
                "\n" +
                "메뉴선택:");
    }

    // 햄버거 메뉴 출력하기
    public void hamburgerMenu(){
        System.out.print("\n=====햄버거 메뉴=====\n" +
                "\n" +
                "1. 와퍼 (6900원)\n" +
                "2. 큐브 스테이크 와퍼 (8900원)\n" +
                "3. 콰트로 치즈 와퍼 (7900원)\n" +
                "4. 몬스터 와퍼 (9300원)\n" +
                "5. 통새우 와퍼 (7900원)\n" +
                "6. 블랙바베큐 와퍼 (9300원)\n" +
                "\n" +
                "메뉴선택 (0을 선택 시 홈으로): ");
    }
    // 사이드 메뉴 출력하기
    public void sideMenu(){
        System.out.print("\n=====사이드 메뉴=====\n" +
                "\n" +
                "1. 너겟킹 (2500원)\n" +
                "2. 해쉬 브라운 (1800원)\n" +
                "3. 치즈스틱 (1200원)\n" +
                "4. 어니언링 (2400원)\n" +
                "5. 바삭킹 (3000원)\n" +
                "6. 감자튀김 (2000원)\n" +
                "\n" +
                "메뉴선택 (0을 선택 시 홈으로):");
    }
    // 음료 메뉴 출력하기
    public void drinkMenu(){
        System.out.print("\n=====음료 메뉴=====\n" +
                "\n" +
                "1. 코카콜라 (2000원)\n" +
                "2. 코카콜라 제로 (2000원)\n" +
                "3. 펩시 (2000원)\n" +
                "4. 펩시 제로 (2000원)\n" +
                "5. 스프라이트 (2000원)\n" +
                "6. 스프라이트 제로 (2000원)\n" +
                "\n" +
                "메뉴선택 (0을 선택 시 홈으로):");
    }
    // 장바구니에 담긴 메뉴 + 수량
    public void shoppingCartMenu(ShoppingCart shoppingCart){
        System.out.print("\n===== 장바구니 =====\n");

        //담긴 메뉴 출력
        shoppingCart.printItems();

        //장바구니 메뉴출력
        System.out.println("\n====================\n" +
                "1. 주문하기 \n" +
                "2. 수량 조절하기\n" +
                "3. 삭제하기\n");

        //총 가격 출력
        System.out.println("총 가격: " +
                shoppingCart.totalCost() + "원");

        System.out.print("\n" +
                "메뉴선택 (0을 선택 시 홈으로):");
    }


    //주문완료 메세지 출력하기
    public void addComplete(){
        System.out.println("담았습니다\n");
    }
    public void orderComplete() {
        System.out.println("\n주문이 완료되었습니다!");
    }

    //수량 조절하기
    public void adjustQuantityMenu(ShoppingCart shoppingCart) {
        System.out.println("\n===== 수량 조절하기 =====\n" +
                "\n" +
                "현재 장바구니력\n");
        //현재 장바구니에 담긴거 출력
        shoppingCart.printNumItems();
        System.out.print("\n수량을 조절할 메뉴 번호를 선택하세요 (0을 선택 시 홈으로): ");
    }

    //삭제하기
    public void delete(ShoppingCart shoppingCart) {
        System.out.println("\n===== 삭제하기 =====\n" +
                "\n" +
                "현재 장바구니기\n");
        //현재 장바구니에 담긴거 출력
        shoppingCart.printNumItems();
        System.out.print("\n삭제할 메뉴 번호를 선택하세요 (0을 선택 시 홈으로): ");
    }

    public void exit() {
        System.out.println("프로그램을 종료합니다.");
    }
}