package visitor.product.model;

import visitor.product.visitor.Visitor;

public class Laptop implements Product {
    private int id;
    private String name;
    private long price;
    private int weight;
    private int ram;

    public Laptop(int id, String name, long price, int weight, int ram) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.weight = weight;
        this.ram = ram;
    }

    @Override
    public String accept(Visitor visitor) {
        return visitor.visitLaptop(this);
    }

    @Override
    public void move(int x, int y) {
    }

    @Override
    public void draw() {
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

    public int getRam() {
        return ram;
    }
}
