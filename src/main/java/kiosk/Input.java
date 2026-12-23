package kiosk;
import java.util.Scanner;

public class  Input {
    private static final Scanner scanner = new Scanner(System.in);

    public static String inputHome() {
        System.out.println("메뉴선택:");
        return scanner.nextLine();
    }
    public static String inputMenu() {
        System.out.println("메뉴선택 (0을 선택 시 홈으로): ");
        return scanner.nextLine();
    }

    public static String inputChange() {
        System.out.println("수량을 조절할 메뉴 번호를 선택하세요 (0을 선택 시 홈으로): ");
        return scanner.nextLine();
    }

    public static String inputQuantity() {
        System.out.println("변경할 수량을 입력하세요: ");
        return scanner.nextLine();
    }


}
