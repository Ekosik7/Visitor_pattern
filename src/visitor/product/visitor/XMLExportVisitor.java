package visitor.product.visitor;

import visitor.product.model.*;

public class XMLExportVisitor implements Visitor {

    public String export(Product... args) {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>").append("\n");
        for (Product product : args) {
            sb.append(product.accept(this)).append("\n");
        }
        return sb.toString();
    }

    public String visitItem(Item i) {
        return "<item>" + "\n" +
                "    <id>" + i.getId() + "</id>" + "\n" +
                "    <name>" + i.getName() + "</name>" + "\n" +
                "    <price>" + i.getPrice() + "</price>" + "\n" +
                "    <weight>" + i.getWeight() + "</weight>" + "\n" +
                "</item>";
    }

    public String visitPhone(Phone p) {
        return "<phone>" + "\n" +
                "    <id>" + p.getId() + "</id>" + "\n" +
                "    <name>" + p.getName() + "</name>" + "\n" +
                "    <price>" + p.getPrice() + "</price>" + "\n" +
                "    <weight>" + p.getWeight() + "</weight>" + "\n" +
                "    <brand>" + p.getBrand() + "</brand>" + "\n" +
                "</phone>";
    }

    public String visitLaptop(Laptop l) {
        return "<laptop>" + "\n" +
                "    <id>" + l.getId() + "</id>" + "\n" +
                "    <name>" + l.getName() + "</name>" + "\n" +
                "    <price>" + l.getPrice() + "</price>" + "\n" +
                "    <weight>" + l.getWeight() + "</weight>" + "\n" +
                "    <ram>" + l.getRam() + "</ram>" + "\n" +
                "</laptop>";
    }

    public String visitBundle(Bundle b) {
        return "<bundle>" + "\n" +
                "   <id>" + b.getId() + "</id>" + "\n" +
                sub(b) +
                "</bundle>";
    }

    private String sub(Bundle b) {
        StringBuilder sb = new StringBuilder();
        for (Product p : b.items) {
            String obj = p.accept(this);
            obj = "    " + obj.replace("\n", "\n    ") + "\n";
            sb.append(obj);
        }
        return sb.toString();
    }
}
