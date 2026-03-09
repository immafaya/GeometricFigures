public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Метод для расчета площади прямоугольника
    public double getArea() {
        return width * height;
    }
}
