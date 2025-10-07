import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Rectangle(new Point(1, 2), 4, 6));
        shapes.add(new Square(new Point(3, 3), 5));
        shapes.add(new Circle(new Point(0, 0), 2.5));

        System.out.println("Tổng số hình đã khởi tạo: " + Shape.getShapeCount());
        System.out.println("=== Danh sách các hình ===");
        for (Shape s : shapes) {
            System.out.println(s.getInfo());
        }

        System.out.println("=== Danh sách tâm điểm ===");
        for (Shape s : shapes) {
            System.out.println(s.getCenterPoint());
        }
    }
}
