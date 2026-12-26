package kiosk;

import java.util.Scanner;

public class Input {
    private static Scanner scanner = new Scanner(System.in);

    public static int readNumber(String message){
        System.out.print(message);
        String text = scanner.nextLine();
        int number = Integer.parseInt(text); //글자 -> 숫자
        return number;
    }

    // min부터 max까지의 숫자만 받는다. 범위 밖이면 예외
    public static int readNumberBetween(String message, int min, int max){
        int number = readNumber(message);
        if (number < min || number > max) {
            throw new IllegalArgumentException(min + "부터 " + max + "까지의 숫자만 입력할 수 있습니다.");
        }
        return number;
    }
}