import java.util.*;
public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String again = "yes";
        while (again.equalsIgnoreCase("yes")) {
            System.out.print("Enter number of subjects: ");
            int n = sc.nextInt(), total = 0;
            for (int i = 1; i <= n; i++) {
                System.out.print("Marks for subject " + i + ": ");
                total += sc.nextInt();
            }
            double avg = (double) total / n;
            String grade = avg >= 90 ? "A+" : avg >= 80 ? "A" : avg >= 70 ? "B" :
                           avg >= 60 ? "C" : avg >= 50 ? "D" : "F";
            System.out.println("Total: " + total + "\nAverage: " + avg + "\nGrade: " + grade);
            System.out.print("Calculate again? (yes/no): ");
            again = sc.next();
        }
        sc.close();
    }
}