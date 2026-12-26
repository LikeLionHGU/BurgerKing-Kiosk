package kiosk;

import java.util.List;

public class Kiosk {
    private final Cart cart = new Cart();

    public void run() {
        while (true) {
            Output.printHome();
            int choice = Input.readNumberBetween("메뉴선택: ", 1, 5);

            if (choice == 1){
                chooseMenu("햄버거", MenuBoard.getBurgers());
            }
            if (choice == 2){
                chooseMenu("사이드", MenuBoard.getSides());
            }
            if (choice == 3){
                chooseMenu("음료", MenuBoard.getDrinks());
            }
            if (choice == 4){
                boolean ordered = openCart();
                if (ordered){
                    break;
                }
            }
            if (choice == 5){
                Output.printMessage("이용해 주셔서 감사합니다.");
                break;
            }
        }
    }

    private void chooseMenu(String title, List<Menu> menus) {
        Output.printMenu(title, menus);
        int number = Input.readNumberBetween("메뉴선택 (0을 선택 시 홈으로): ", 0, menus.size());
        if (number == 0){
            return;
        }
        Menu menu = menus.get(number - 1);
        cart.add(menu);
        Output.printMessage(menu.getName() + " 1개를 장바구니에 담았습니다.");
    }

    // 주문을 완료하면 true, 홈으로 가면 false를 돌려준다
    private boolean openCart() {
        while (true) {
            if (cart.isEmpty()){
                Output.printMessage("장바구니가 비어 있습니다.");
                return false;
            }
            Output.printCart(cart);
            int choice = Input.readNumberBetween("메뉴선택 (0을 선택 시 홈으로): ", 0, 3);

            if (choice == 0){
                return false;
            }
            if (choice == 1){
                Output.printMessage("주문이 완료되었습니다. 감사합니다.");
                return true;
            }
            if (choice == 2){
                boolean goHome = changeQuantity();
                if (goHome){
                    return false;
                }
            }
            if (choice == 3){
                boolean goHome = removeMenu();
                if (goHome){
                    return false;
                }
            }
        }
    }

    // 0을 골라 홈으로 가면 true를 돌려준다
    private boolean changeQuantity() {
        Output.printNumberedCart("수량 조절하기", cart);
        int number = Input.readNumberBetween("수량을 조절할 메뉴 번호를 선택하세요 (0을 선택 시 홈으로): ", 0, cart.size());
        if (number == 0){
            return true;
        }
        int quantity = Input.readNumberBetween("변경할 수량을 입력하세요: ", 1, 50);
        cart.changeQuantity(number, quantity);
        Output.printMessage("수량이 변경되었습니다.");
        return false;
    }

    // 0을 골라 홈으로 가면 true를 돌려준다
    private boolean removeMenu() {
        Output.printNumberedCart("삭제하기", cart);
        int number = Input.readNumberBetween("삭제할 메뉴 번호를 선택하세요 (0을 선택 시 홈으로): ", 0, cart.size());
        if (number == 0){
            return true;
        }
        int answer = Input.readNumberBetween("정말 삭제 하시겠습니까? (0: 취소 및 홈으로 1: 삭제): ", 0, 1);
        if (answer == 0){
            return true;
        }
        cart.remove(number);
        Output.printMessage("삭제되었습니다.");
        return false;
    }
}