package kiosk;

public class Menu {
    String name;
    int price;
    int count = 0;

    Menu(){
    }

    Menu(String name, int price){
        this.name = name;
        this.price = price;
        count++;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
