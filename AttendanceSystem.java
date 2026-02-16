package testingwork;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AttendanceSystem {

   
    public static double calculateAverage(int[] marks) {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        String[] names = new String[n];
        int[] marks = new int[n];

        
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.print("Enter name: ");
            names[i] = sc.nextLine();

            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();
            sc.nextLine(); 
        }

        System.out.println("\n--- Student Details ---");

       
        for (int i = 0; i < n; i++) {
            System.out.println("Name: " + names[i] + " | Marks: " + marks[i]);

            if (marks[i] < 35) {
                System.out.println("Needs Improvement");
            }
        }

        
        double average = calculateAverage(marks);
        System.out.println("\nAverage Marks: " + average);

        
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("Program ended at: " + now.format(format));

        sc.close();
    }
}
