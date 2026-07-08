import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        System.out.print("Enter Java Marks: ");
        int javaMarks = sc.nextInt();

        System.out.print("Enter Python Marks: ");
        int pythonMarks = sc.nextInt();

        System.out.print("Enter C Marks: ");
        int cMarks = sc.nextInt();

        int total = javaMarks + pythonMarks + cMarks;
        double average = total / 3.0;

        System.out.println("\n----- Student Report -----");
        System.out.println("Student Name : " + name);
        System.out.println("Roll Number  : " + rollNo);
        System.out.println("Total Marks  : " + total);
        System.out.println("Average      : " + average);

        if (average >= 90) {
            System.out.println("Grade : A");
        } else if (average >= 80) {
            System.out.println("Grade : B");
        } else if (average >= 70) {
            System.out.println("Grade : C");
        } else if (average >= 60) {
            System.out.println("Grade : D");
        } else if (average >= 50) {
            System.out.println("Grade : E");
        } else {
            System.out.println("Grade : F");
        }

        sc.close();
    }
}