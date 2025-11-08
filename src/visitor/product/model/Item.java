package visitor.product.model;

import visitor.product.visitor.Visitor;

public class Item implements Product {
    private int id;
    private String name;
    private long price;
    private int weight;

    public Item() {
    }

    public Item(int id, String name, long price, int weight) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.weight = weight;
    }

    @Override
    public void move(int x, int y) {
    }

    @Override
    public void draw() {
    }

    @Override
    public String accept(Visitor visitor) {
        return visitor.visitItem(this);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getPrice() {
        return price;
    }

    public int getWeight() {
        return weight;
    }
}
