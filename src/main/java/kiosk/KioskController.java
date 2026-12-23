package kiosk;

public class KioskController {

    // should show output but also have the switch logic,
    public static void KioskMenu() {

        while(true) {
            Output.displayHome();
            int input = Integer.parseInt(Input.inputHome()) ;
            switch (input) {
                case 5:
                    System.out.println("end" );
                    return;

                default:
                    throw new IllegalArgumentException("Wrong input.");
            }
        }
    }
}
