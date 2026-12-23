package kiosk;

import java.util.Scanner;

public class Order {
    /*
    - 햄버거 또는 사이드 또는 음료 리스트를 가격과 함께 출력해야 한다 (각 메뉴는 아래의 항목으로 고정한다)
      <img width="704" alt="image" src="https://github.com/LikeLionHGU/BurgerKing-Kiosk/assets/95361587/8e559bb7-8e7b-4999-9e9d-cbae4fdc4412">

    - 사용자는 출력된 메뉴 중 하나를 선택할 수 있어야 한다
    - 선택한 메뉴는 장바구니에 담겨야 한다
    - 메뉴를 선택한 뒤에는 완료 메세지 출력 후 홈으로 이동해야 한다
    */

    Scanner sc = new Scanner(System.in);
    PrintMenu printMenu = new PrintMenu();
    ShoppingCart shoppingCart;

    public Order(ShoppingCart shoppingCart){
        this.shoppingCart = shoppingCart;
    }

    public void choice(int option) throws IllegalArgumentException{
        if(option == 1) printMenu.hamburgerMenu();
        else if(option == 2) printMenu.sideMenu();
        else if(option == 3) printMenu.drinkMenu();
        else throw new IllegalArgumentException();

        int menu = sc.nextInt();
        //0인지 확인 아닐시 선택한 메뉴 장바구니에 담기
        if(menu != 0){
            shoppingCart.add(option,menu);
            printMenu.addComplete();//완료메세지 출력
        }
    }
}
