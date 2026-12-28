package kiosk;

import java.util.ArrayList;

public class MenuBoard {
    private ArrayList<Menu> burgers = new ArrayList<>();
    private ArrayList<Menu> sides = new ArrayList<>();
    private ArrayList<Menu> drinks = new ArrayList<>();

    public MenuBoard() {
        burgers.add(new Menu("와퍼", 6900));
        burgers.add(new Menu("큐브 스테이크 와퍼", 8900));
        burgers.add(new Menu("콰트로 치즈 와퍼", 7900));
        burgers.add(new Menu("몬스터 와퍼", 9300));
        burgers.add(new Menu("통새우 와퍼", 7900));
        burgers.add(new Menu("블랙바베큐 와퍼", 9300));

        sides.add(new Menu("너겟킹", 2500));
        sides.add(new Menu("해쉬 브라운", 1800));
        sides.add(new Menu("치즈스틱", 1200));
        sides.add(new Menu("어니언링", 2400));
        sides.add(new Menu("바삭킹", 3000));
        sides.add(new Menu("감자튀김", 2000));

        drinks.add(new Menu("코카콜라", 2000));
        drinks.add(new Menu("코카콜라 제로", 2000));
        drinks.add(new Menu("펩시", 2000));
        drinks.add(new Menu("펩시 제로", 2000));
        drinks.add(new Menu("스프라이트", 2000));
        drinks.add(new Menu("스프라이트 제로", 2000));
    }

    public ArrayList<Menu> getBurgers() {
        return burgers;
    }

    public ArrayList<Menu> getSides() {
        return sides;
    }

    public ArrayList<Menu> getDrinks() {
        return drinks;
    }
}