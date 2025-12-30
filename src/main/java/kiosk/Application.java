package kiosk;
import java.util.*;

public class Application {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int selectedMenu = 0;
        Menu menuAdded = new Menu();
        ArrayList<Menu> shoppingCart = new ArrayList<Menu>();

        while(selectedMenu != 5){
            System.out.print("\n=====홈=====\n" +
                    "\n" +
                    "1. 햄버거\n" +
                    "2. 사이드\n" +
                    "3. 음료\n" +
                    "4. 장바구니\n" +
                    "5. 종료\n" +
                    "\n" +
                    "메뉴선택:");
            selectedMenu = s.nextInt();
            menuAdded = showMenu(selectedMenu, shoppingCart);

            if(menuAdded.getPrice() != 0){
                boolean exist = false;
                int shoppingCartIndex = -1;
                for(Menu m : shoppingCart){
                    shoppingCartIndex++;
                    if(m.getName().equals(menuAdded.getName())){
                        if(menuAdded.getPrice() == -1){
                            shoppingCart.remove(shoppingCartIndex);
                        }
                        m.count++;
                        m.price += menuAdded.getPrice();
                        exist = true;
                        break;
                    }
                }
                if(!exist) shoppingCart.add(menuAdded);
            }
        }
    }

    public static Menu showMenu(int selected, ArrayList<Menu> shoppingCart) {
        Scanner s = new Scanner(System.in);
        int selectedMenu;
        Menu menu = new Menu();
        switch (selected){
            case 1:
                System.out.print("\n=====햄버거 메뉴=====\n" +
                    "\n" +
                    "1. 와퍼 (6900원)\n" +
                    "2. 큐브 스테이크 와퍼 (8900원)\n" +
                    "3. 콰트로 치즈 와퍼 (7900원)\n" +
                    "4. 몬스터 와퍼 (9300원)\n" +
                    "5. 통새우 와퍼 (7900원)\n" +
                    "6. 블랙바베큐 와퍼 (9300원)\n" +
                    "\n" +
                    "메뉴선택 (0을 선택 시 홈으로):");
                return addMenu(1);
            case 2:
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
                return addMenu(2);
            case 3:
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
                return addMenu(3);
            case 4:
                int totalPrice = 0;
                System.out.println("\n===== 장바구니 =====\n");
                for(Menu m : shoppingCart){
                        System.out.println("- " + m.getName() + " " + m.getCount() + "개");
                        totalPrice += m.getPrice();
                }
                System.out.println("\n====================");
                System.out.print("1. 주문하기 \n" +
                        "2. 수량 조절하기\n" +
                        "3. 삭제하기 \n" +
                        "\n" +
                        "총 가격: " + totalPrice + "원\n\n메뉴선택 (0을 선택 시 홈으로):"); // 0이랑 1이랑 같은기능 아닌겨...??
                selectedMenu = s.nextInt();
                switch (selectedMenu){
                    case 0, 1:
                        return new Menu("",0); // 빈 메뉴를 리스트에 넣고 주문하기 화면으로 돌아감
                    case 2:
                        // 수량 조절
                        int adjustSelected;
                        int adjustCount;
                        System.out.println("\n===== 수량 조절하기 =====\n\n현재 장바구니\n");
                        for(Menu m : shoppingCart){
                            System.out.println("- " + m.getName() + " " + m.getCount() + "개");
                            totalPrice += m.getPrice();
                        }
                        System.out.print("\n수량을 조절할 메뉴 번호를 선택하세요 (0을 선택 시 홈으로):");
                        adjustSelected = s.nextInt();
                        if(adjustSelected == 0) return new Menu("",0);
                        System.out.print("변경할 수량을 입력하세요:");
                        adjustCount = s.nextInt();
                        shoppingCart.get(adjustSelected-1).price = shoppingCart.get(adjustSelected-1).price * (adjustCount / shoppingCart.get(adjustSelected-1).count); //변경 메뉴의 가격조정
                        shoppingCart.get(adjustSelected-1).count = adjustCount;
                        return new Menu("",0);
                    case 3:
                        // 품목 삭제
                        int deleteSelected;
                        int deleteDecision;
                        System.out.println("===== 삭제하기 =====\n\n현재 장바구니\n");
                        for(Menu m : shoppingCart){
                            System.out.println("- " + m.getName() + " " + m.getCount() + "개");
                            totalPrice += m.getPrice();
                        }
                        System.out.print("\n삭제할 메뉴 번호를 선택하세요 (0을 선택 시 홈으로):");
                        deleteSelected = s.nextInt();
                        if(deleteSelected == 0) return new Menu("",0);
                        System.out.print("정말 삭제 하시겠습니까? (0: 취소 및 홈으로 1: 삭제):");
                        deleteDecision = s.nextInt();
                        switch (deleteDecision){
                            case 0:
                                return new Menu("",0);
                            case 1:
                                return new Menu(shoppingCart.get(deleteSelected-1).getName(), -1);
                            default:
                                throw new IllegalArgumentException("잘못된 값 입력");
                        }
                    default:
                }
            case 5:
                return new Menu("",0);
            default:
                throw new IllegalArgumentException("잘못된 값 입력");
        }
    }

    public static Menu addMenu(int menuType){
        Scanner s = new Scanner(System.in);
        int input = s.nextInt();
        switch (menuType) {
            case 1:
                switch (input) {
                    case 1:
                        return new Menu("와퍼", 6900);
                    case 2:
                        return new Menu("큐브 스테이크 와퍼", 8900);
                    case 3:
                        return new Menu("콰트로 치즈 와퍼", 7900);
                    case 4:
                        return new Menu("몬스터 와퍼", 9300);
                    case 5:
                        return new Menu("통새우 와퍼", 7900);
                    case 6:
                        return new Menu("블랙바베큐 와퍼", 9300);
                    case 0:
                        return new Menu("",0); // 빈 메뉴를 리스트에 넣고 주문하기 화면으로 돌아감
                    default:
                        throw new IllegalArgumentException("잘못된 값 입력");
                }
            case 2:
                switch (input) {
                    case 1:
                        return new Menu("너겟킹", 2500);
                    case 2:
                        return new Menu("해쉬 브라운", 1800);
                    case 3:
                        return new Menu("치즈스틱", 1200);
                    case 4:
                        return new Menu("어니언링", 2400);
                    case 5:
                        return new Menu("바삭킹", 3000);
                    case 6:
                        return new Menu("감자튀김", 2000);
                    case 0:
                        return new Menu("",0); // 빈 메뉴를 리스트에 넣고 주문하기 화면으로 돌아감
                    default:
                        throw new IllegalArgumentException("잘못된 값 입력");
                }
            case 3:
                switch (input) {
                    case 1:
                        return new Menu("코카콜라", 2000);
                    case 2:
                        return new Menu("코카콜라 제로", 2000);
                    case 3:
                        return new Menu("펩시", 2000);
                    case 4:
                        return new Menu("펩시 제로", 2000);
                    case 5:
                        return new Menu("스프라이트", 2000);
                    case 6:
                        return new Menu("스프라이트 제로", 2000);
                    case 0:
                        return new Menu("",0); // 빈 메뉴를 리스트에 넣고 주문하기 화면으로 돌아감
                    default:
                        throw new IllegalArgumentException("잘못된 값 입력");
                }
            default:
                return new Menu("",0);
        }
    }
}