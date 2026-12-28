package kiosk;

import java.util.ArrayList;

public class Application {

    public static void main(String[] args) {
        MenuBoard menuBoard = new MenuBoard();
        Cart cart = new Cart();

        boolean isRunning = true;
        while (isRunning) {
            OutputView.printHome();
            int choice = InputView.readNumber("메뉴선택: ", 1, 5);

            if (choice == 1) {
                selectMenu("햄버거", menuBoard.getBurgers(), cart);
            } else if (choice == 2) {
                selectMenu("사이드", menuBoard.getSides(), cart);
            } else if (choice == 3) {
                selectMenu("음료", menuBoard.getDrinks(), cart);
            } else if (choice == 4) {
                boolean ordered = manageCart(cart);
                if (ordered) {
                    isRunning = false;
                }
            } else {
                OutputView.printExit();
                isRunning = false;
            }
        }
    }

    // 카테고리 메뉴를 보여 주고, 고른 메뉴를 장바구니에 담는다
    private static void selectMenu(String category, ArrayList<Menu> menus, Cart cart) {
        OutputView.printMenus(category, menus);
        int choice = InputView.readNumber("메뉴선택 (0을 선택 시 홈으로): ", 0, menus.size());
        if (choice == 0) {
            return;
        }
        Menu selected = menus.get(choice - 1);
        cart.add(selected);
        OutputView.printAddComplete(selected);
    }

    // 장바구니 화면. 주문을 완료하면 true, 홈으로 돌아가면 false를 돌려준다
    private static boolean manageCart(Cart cart) {
        while (true) {
            OutputView.printCart(cart);
            int choice = InputView.readNumber("메뉴선택 (0을 선택 시 홈으로): ", 0, 3);

            if (choice == 0) {
                return false;
            }
            if (choice == 1) {
                if (cart.isEmpty()) {
                    OutputView.printEmptyCart();
                    return false;
                }
                OutputView.printOrderComplete(cart);
                return true;
            }

            boolean goHome = false;
            if (choice == 2) {
                goHome = changeQuantity(cart);
            }
            if (choice == 3) {
                goHome = deleteItem(cart);
            }
            if (goHome) {
                return false;
            }
        }
    }

    // 수량 조절하기. 0을 골라 홈으로 가면 true를 돌려준다
    private static boolean changeQuantity(Cart cart) {
        if (cart.isEmpty()) {
            OutputView.printEmptyCart();
            return false;
        }
        OutputView.printNumberedCart("수량 조절하기", cart);
        int number = InputView.readNumber("수량을 조절할 메뉴 번호를 선택하세요 (0을 선택 시 홈으로): ", 0, cart.size());
        if (number == 0) {
            return true;
        }
        int quantity = InputView.readNumber("변경할 수량을 입력하세요: ", 1, 50);
        cart.changeQuantity(number - 1, quantity);
        OutputView.printQuantityChanged();
        return false;
    }

    // 삭제하기. 0을 골라 홈으로 가면 true를 돌려준다
    private static boolean deleteItem(Cart cart) {
        if (cart.isEmpty()) {
            OutputView.printEmptyCart();
            return false;
        }
        OutputView.printNumberedCart("삭제하기", cart);
        int number = InputView.readNumber("삭제할 메뉴 번호를 선택하세요 (0을 선택 시 홈으로): ", 0, cart.size());
        if (number == 0) {
            return true;
        }
        int confirm = InputView.readNumber("정말 삭제 하시겠습니까? (0: 취소 및 홈으로 1: 삭제): ", 0, 1);
        if (confirm == 0) {
            return true;
        }
        cart.remove(number - 1);
        OutputView.printDeleted();
        return false;
    }
}