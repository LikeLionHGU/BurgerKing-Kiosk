package kiosk;

import java.util.Scanner;

public class AdjustQuantity {
    /*
    * 현재 장바구니에 담겨있는 항목과 수량을 출력해야 한다
    - 사용자는 수정할 항목을 선택할 수 있어야 한다
    - 사용자는 수정할 수량을 선택할 수 있어야 한다
    - 수정할 수 있는 수량의 도메인은 다음과 같다
        - 1 ≤ n ≤ 50
    - 수정을 완료하면 메세지 출력 후 장바구니 화면으로 돌아와야 한다
    * */
    Scanner sc = new Scanner(System.in);
    PrintMenu printMenu = new PrintMenu();

    public void edit(ShoppingCart shoppingCart) throws IllegalArgumentException{
        printMenu.adjustQuantityMenu(shoppingCart);
        int menu = sc.nextInt();

        if(menu == 0){ return; }//홈으로

        System.out.print("\n변경할 수량을 입력하세요:");
        int adjustQuantity = sc.nextInt();
        if(adjustQuantity >= 1 && adjustQuantity <= 50){
            shoppingCart.changeQuantity(menu, adjustQuantity);//변경할 수량 넘기기 -> 업데이트~~
            System.out.println("수량이 변경되었습니다.");
            shoppingCart.menu(shoppingCart);
        }
        else
            throw new IllegalArgumentException();
    }
}
