public class Rectangle extends Shape {
    protected double width;
    protected double height;

    public Rectangle(Point centerPoint, double width, double height) {
        super(centerPoint);
        this.width = width;
        this.height = height;
    }

    @Override
    public String getInfo() {
        return "Rectangle - center: " + centerPoint +
                ", width: " + width + ", height: " + height;
    }
}
