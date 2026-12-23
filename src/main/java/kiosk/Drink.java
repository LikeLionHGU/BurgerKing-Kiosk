package kiosk;

import java.util.List;

public class Drink extends Menu{
    public static final List<Menu> MENUS = List.of(
            new Drink("코카콜라", 2000),
            new Drink("코카콜라 제로", 2000),
            new Drink("펩시", 2000),
            new Drink("펩시 제로", 2000),
            new Drink("스프라이트", 2000),
            new Drink("스프라이트 제로", 2000)
    );
    public Drink(String name, int cost){
        super(name, cost);
    }

}
