package visitor.product.visitor;

import visitor.product.model.Item;
import visitor.product.model.Phone;
import visitor.product.model.Laptop;
import visitor.product.model.Bundle;

public interface Visitor {
    String visitItem(Item item);
    String visitPhone(Phone phone);
    String visitLaptop(Laptop laptop);
    String visitBundle(Bundle bundle);
}
