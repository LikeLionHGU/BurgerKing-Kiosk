package kiosk;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) throws IllegalArgumentException{
        Scanner sc = new Scanner(System.in);
        PrintMenu printMenu = new PrintMenu();
        ShoppingCart shoppingCart = new ShoppingCart();
        Order order = new Order(shoppingCart);

        int menu = 0;
        //홈 화면 출력 및 선택 화면을 이동
        while(menu != 5){
            printMenu.homeMenu();
            menu = sc.nextInt();
            switch (menu){
                case 1: case 2: case 3: order.choice(menu); break;
                case 4: shoppingCart.menu(shoppingCart); break;
                case 5: printMenu.exit(); break;//종료 입력시 프로그램 종료
                default: throw new IllegalArgumentException();
            }
        }


    }
}