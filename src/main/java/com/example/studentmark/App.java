
package com.example.studentmark;

public class App {

    public int calculateTotal(int maths, int science, int english) {
        return maths + science + english;
    }

    public double calculateAverage(int total) {
        return total / 3.0;
    }

    public static void main(String[] args) {

        App student = new App();

        int total = student.calculateTotal(80, 90, 70);
        double average = student.calculateAverage(total);

        System.out.println("Maths: 80");
        System.out.println("Science: 90");
        System.out.println("English: 70");
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
    }
}
