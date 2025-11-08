package visitor.product.model;

import visitor.product.visitor.Visitor;

public interface Product {
    void move(int x, int y);
    void draw();
    String accept(Visitor visitor);
}
