package visitor.product.model;

import visitor.product.visitor.Visitor;

import java.util.ArrayList;
import java.util.List;

public class Bundle implements Product {
    public int id;
    public List<Product> items = new ArrayList<>();

    public Bundle(int id) {
        this.id = id;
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

    @Override
    public String accept(Visitor visitor) {
        return visitor.visitBundle(this);
    }

    public void add(Product product) {
        items.add(product);
    }
}
