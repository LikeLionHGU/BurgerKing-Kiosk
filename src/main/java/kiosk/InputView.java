package kiosk;

import java.util.Scanner;

public class InputView {
    private static Scanner scanner = new Scanner(System.in);

    // 안내문을 출력하고 숫자를 입력받는다. min~max 범위가 아니면 예외
    public static int readNumber(String message, int min, int max) {
        System.out.print(message);
        String input = scanner.nextLine().trim();

        int number = Integer.parseInt(input);
        if (number < min || number > max) {
            throw new IllegalArgumentException("잘못된 입력입니다: " + input);
        }
        return number;
    }
}