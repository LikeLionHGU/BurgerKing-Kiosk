package kiosk;

public class KioskController {
    private static final Cart cart = new Cart();

    private static void selectMenu(Menu[] menus) { //input when menu is shown
        int choice = Integer.parseInt(Input.inputMenu());
        if (choice == 0) {
            return;   // back to home
        }
        if (choice < 0 || choice > menus.length) {
            throw new IllegalArgumentException("Wrong input");
        }
        Menu selected = menus[choice - 1];
        cart.add(selected);
        System.out.println(selected.getName() + " 선택 완료");
    }



    private static boolean runCart() { //show this screen
        while (true) {
            Output.displayCart(cart);
            int choice = Integer.parseInt(Input.inputMenu());
            switch (choice) {
                case 0:
                    return false;   // back to home
                case 1:
                    System.out.println("주문이 완료되었습니다.");
                    return true;    // end the program
                default:
                    throw new IllegalArgumentException("Wrong input");
            }
        }
    }


    // should show output but also have the switch logic,
    public static void KioskMenu() {

        while(true) {
            Output.displayHome();
            int input = Integer.parseInt(Input.inputHome()) ;
            switch (input) {
                case 1 :
                    Output.displayBurgerMenu();
                    selectMenu(Burger.values());
                    break;
                case 2 :
                    Output.displaySideMenu();
                    selectMenu(Side.values());
                    break;
                case 3 :
                    Output.displayDrinkMenu();
                    selectMenu(Drink.values());
                    break;
                case 4 :
                    if (runCart()) { //if return is false end program,
                        return;
                    }
                    break;
                case 5:
                    System.out.println("end" );
                    return;

                default:
                    throw new IllegalArgumentException("Wrong input.");
            }
        }
    }
}
