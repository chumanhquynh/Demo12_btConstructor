package Ex5;

public class Circle {
    Double r;
    public Circle(Double r) {
        this.r = r;
    }

    public double cv() {
        double cv = r * 3.14;
        return cv;
    }

    public double dt() {
        double dt = r * r * 3.14;
        return dt;
    }

}
