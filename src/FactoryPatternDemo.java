public class FactoryPatternDemo {

    public static void main(String[] args) {
        ShapeFactory shapeFactory = new ShapeFactory();
        Shape shape1 = shapeFactory.getShape("CIRCLE");
        if (shape1 != null) {
            System.out.print("Shape 1: ");
            shape1.draw();
        }
        Shape shape2 = shapeFactory.getShape("RECTANGLE");
        if (shape2 != null) {
            System.out.print("Shape 2: ");
            shape2.draw();
        }
        Shape shape3 = shapeFactory.getShape("SQUARE");
        if (shape3 != null) {
            System.out.print("Shape 3: ");
            shape3.draw();
        }
        Shape shape4 = shapeFactory.getShape("TRIANGLE");
        System.out.print("Shape 4 (Invalid): ");
        if (shape4 == null) {
            System.out.println("Cannot create Shape (null).");
        }
    }
}