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
                case 2:
                    if (!changeQuantity()) {
                        return false;   // 0 go home
                    }
                    break;
                case 3:
                    if (!deleteItem()) { //calls new display of deleteitem
                        return false;   // 0 home
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Wrong input");
            }
        }
    }

    private static boolean changeQuantity() {
        Output.displayChangeQuantity(cart);
        int number = Integer.parseInt(Input.inputChange()); //which item to change
        if (number == 0) {
            return false;
        }
        int quantity = Integer.parseInt(Input.inputQuantity()); //amount
        cart.changeQuantity(number, quantity); //change from cart
        System.out.println("Quantity Changed");
        return true;
    }

    private static boolean deleteItem() {
        Output.displayDelete(cart);
        int number = Integer.parseInt(Input.inputDelete()); //which item to delete
        if (number == 0) {
            return false;
        }
        int confirm = Integer.parseInt(Input.inputDeleteConfirm());
        if (confirm == 0) {
            return false;
        }
        if (confirm != 1) {
            throw new IllegalArgumentException("Wrong input.");
        }
        cart.remove(number);
        System.out.println("Deleted");
        return true;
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
