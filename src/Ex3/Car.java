package Ex3;

public class Car {
    String branch;
    int year;
    public Car(String branch, int year) {
        this.branch = branch;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Car{" +
                "branch='" + branch + '\'' +
                ", year=" + year +
                '}';
    }
}
