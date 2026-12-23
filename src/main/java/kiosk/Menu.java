package kiosk;

public class Menu {
    private String name;
    private int cost;
    private int quantity = 0;

    public Menu(String name, int cost){
        this.name = name;
        this.cost = cost;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public int getQuantity() { return quantity; }

    public int getCost() {
        return cost;
    }

    public String getName() {
        return name;
    }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void addQuantity() throws IllegalArgumentException{
        if(quantity == 50){
            throw new IllegalArgumentException();
        }
        this.quantity++;
    }
}
