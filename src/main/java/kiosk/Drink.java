package kiosk;

public enum Drink implements Menu {
    COCA_COLA("코카콜라", 2000),
    COCA_COLA_ZERO("코카콜라 제로", 2000),
    PEPSI("펩시", 2000),
    PEPSI_ZERO("펩시 제로", 2000),
    SPRITE("스프라이트", 2000),
    SPRITE_ZERO("스프라이트 제로", 2000);

    private final String name;
    private final int price;

    Drink(String name, int price) {
        this.name = name;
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
