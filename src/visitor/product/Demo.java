package visitor.product;

import visitor.product.model.*;
import visitor.product.visitor.XMLExportVisitor;

public class Demo {
    public static void main(String[] args) {
        Item charger = new Item(1, "USB-C Charger", 9900, 120);
        Phone phone = new Phone(2, "Acme One", 199000, 180, "Acme");
        Laptop laptop = new Laptop(3, "ZenBook", 599000, 1200, 16);

        Bundle bundle = new Bundle(4);
        bundle.add(charger);
        bundle.add(phone);
        bundle.add(laptop);

        Bundle extra = new Bundle(5);
        extra.add(charger);
        bundle.add(extra);

        export(phone, bundle);
    }

    private static void export(Product... products) {
        XMLExportVisitor exportVisitor = new XMLExportVisitor();
        System.out.println(exportVisitor.export(products));
    }
}
