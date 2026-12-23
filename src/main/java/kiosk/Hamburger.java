package kiosk;

import java.util.List;

public class Hamburger extends Menu{
    public static final List<Menu> MENUS = List.of(
            new Hamburger("와퍼", 6900),
            new Hamburger("큐브 스테이크 와퍼", 8900),
            new Hamburger("콰트로 치즈 와퍼", 7900),
            new Hamburger("몬스터 와퍼", 9300),
            new Hamburger("통새우 와퍼", 7900),
            new Hamburger("블랙바베큐 와퍼", 9300)
    );

    public Hamburger(String name, int cost){
        super(name, cost);
    }
}
