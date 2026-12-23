package kiosk;
import java.util.Scanner;

public class  Input {
    private static final Scanner scanner = new Scanner(System.in);

    public static String inputHome() {
        System.out.println("메뉴선택:");
        return scanner.nextLine();
    }
}
