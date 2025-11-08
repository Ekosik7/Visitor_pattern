package visitor.product.model;

import visitor.product.visitor.Visitor;

public class Phone extends Item {
    private String brand;

    public Phone(int id, String name, long price, int weight, String brand) {
        super(id, name, price, weight);
        this.brand = brand;
    }

    @Override
    public String accept(Visitor visitor) {
        return visitor.visitPhone(this);
    }

    public String getBrand() {
        return brand;
    }
}
