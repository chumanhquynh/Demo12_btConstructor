package Ex4;

public class Rectangle {
    Double length;
    Double width;
    public Rectangle(Double length, Double width) {
        this.length = length;
        this.width = width;
    }
    public Double dt() {
        return length * width;
    }
}
