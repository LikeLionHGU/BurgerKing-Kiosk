package kiosk;

import java.util.Scanner;

public class Delete {
    /*
    - 현재 장바구니에 담겨있는 항목과 수량을 출력해야 한다
    - 사용자는 삭제할 항목을 선택할 수 있어야 한다
    - 삭제하기 전에 사용자의 확인을 받아야 한다
    - 삭제를 완료하면 완료 메세지 출력 후 장바구니 화면으로 돌아와야 한다
    * */
    Scanner sc = new Scanner(System.in);
    PrintMenu printMenu = new PrintMenu();

    public void delete(ShoppingCart shoppingCart) throws IllegalArgumentException {
        printMenu.delete(shoppingCart);

        int number = sc.nextInt();
        if(number == 0){ return; }

        System.out.print("\n정말 삭제 하시겠습니까? (0: 취소 및 홈으로 1: 삭제):");
        int deleteConfirm = sc.nextInt();
        if(deleteConfirm == 0){ return; }
        else if(deleteConfirm == 1){
            shoppingCart.remove(number);
            System.out.println("\n삭제되었습니다.");
            shoppingCart.menu(shoppingCart);
        }
        else{
            throw new IllegalArgumentException();
        }
    }
}
