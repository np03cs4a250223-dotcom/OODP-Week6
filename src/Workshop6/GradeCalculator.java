package Workshop6;

public class GradeCalculator {

    public double calculateAverage(int mark1, int mark2, int mark3) {
        return (mark1 + mark2 + mark3) / 3.0;
    }

    public static void main(String[] args) {

        GradeCalculator gc = new GradeCalculator();

        double average = gc.calculateAverage(80, 70, 90);

        System.out.println("Average Grade: " + average);
    }
}