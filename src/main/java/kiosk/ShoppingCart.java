package kiosk;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShoppingCart {
    Scanner sc = new Scanner(System.in);
    PrintMenu printMenu = new PrintMenu();
    AdjustQuantity adjustQuantity = new AdjustQuantity();
    Delete delete = new Delete();

    public ShoppingCart(){}

    public void menu(ShoppingCart shoppingCart) throws IllegalArgumentException{
        printMenu.shoppingCartMenu(this);
        /*1. 주문하기
        2. 수량 조절하기
        3. 삭제하기 */

        int menu = sc.nextInt();

        if(menu == 1) {
            printMenu.orderComplete();//1.주문하기: 주문완료 메세지를 출력
            System.exit(0); //애플리케이션을 종료
        }
        else if(menu == 2) adjustQuantity.edit(shoppingCart);//2. 수량조절하기
        else if(menu == 3) delete.delete(shoppingCart);//3. 삭제하기
        else if(menu == 0) return;
        else{
            throw new IllegalArgumentException();
        }
    }

    List<Menu> items = new ArrayList<>();//담은 메뉴

    public void add(int option, int menu) throws IllegalArgumentException{
        if (menu < 1 || menu > 6) throw new IllegalArgumentException();

        Menu selected = null;
        if(option == 1){ selected = Hamburger.MENUS.get(menu-1);}//햄버거인 경우
        else if(option == 2){ selected = Side.MENUS.get(menu - 1);}//사이드인 경우
        else if (option == 3){ selected = Drink.MENUS.get(menu - 1);}//음료인 경우
        else throw new IllegalArgumentException();

        if(!items.contains(selected)){ //처음 담기
            items.add(selected);
        }
        selected.addQuantity(); //수량 + 1
    }

    public void printItems() {// - 으로 출력
        for(Menu item : items){
            System.out.println("- " + item.getName() + " " + item.getQuantity() + "개");
        }
    }

    public void printNumItems() {// 1. 로 츌력
        int i = 1;
        for(Menu item : items){
            System.out.println(i + ". " + item.getName() + " " + item.getQuantity() + "개");
            i++;
        }
    }

    public void changeQuantity(int number, int quantity){
        if (number < 1 || number > items.size()) throw new IllegalArgumentException();
        items.get(number - 1).setQuantity(quantity);
    }

    public void remove(int number){
        if (number < 1 || number > items.size()) throw new IllegalArgumentException();
        items.get(number - 1).setQuantity(0);
        items.remove(number - 1);
    }

    public int totalCost() {
        int total = 0;
        for(Menu item: items){
            total += item.getQuantity() * item.getCost();
        }
        return total;
    }
}
