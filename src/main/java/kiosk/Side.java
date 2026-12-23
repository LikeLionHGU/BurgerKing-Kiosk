package kiosk;

public enum Side implements Menu {
    NUGGET_KING("너겟킹", 2500),
    HASH_BROWN("해쉬 브라운", 1800),
    CHEESE_STICK("치즈스틱", 1200),
    ONION_RING("어니언링", 2400),
    BASAK_KING("바삭킹", 3000),
    FRENCH_FRIES("감자튀김", 2000);

    private final String name;
    private final int price;

    Side(String name, int price) {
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
