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


}
