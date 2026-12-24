package kiosk;

public enum Burger implements Menu {
    WHOPPER("와퍼", 6900),
    CUBE_STEAK("큐브 스테이크 와퍼", 8900),
    CHEESE_WHOPPER("콰트로 치즈 와퍼", 7900),
    MONSTER_WHOPPER("몬스터 와퍼", 9300),
    SHRIMP_WHOPPER("통새우 와퍼", 7900),
    BLACK_WHOPPER("블랙바베큐 와퍼", 9300);


    private final String name;
    private final int price;
    Burger(String name, int price) {
        this.name = name ;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }
    @Override
    public int getPrice() {

        return price;
    }




}
