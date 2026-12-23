package kiosk;

import java.util.List;

public class Side extends Menu{
    public static final List<Menu> MENUS = List.of(
            new Side("너겟킹", 2500),
            new Side("해쉬 브라운", 1800),
            new Side("치즈스틱", 1200),
            new Side("어니언링", 2400),
            new Side("바삭킹", 3000),
            new Side("감자튀김", 2000)
    );

    public Side(String name, int cost){
        super(name, cost);
    }
}
