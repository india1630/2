import java.util.Scanner;

public class StudentMarksAnalyzer {
    static final int MAX_STUDENTS = 50;
    static final int NUM_SUBJECTS = 3;
    static String[] subjects = {"Math", "Science", "English"};
    static String[] studentNames = new String[MAX_STUDENTS];
    static int[][] marks = new int[MAX_STUDENTS][NUM_SUBJECTS];
    static int studentCount = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Marks Analyzer ---");
            System.out.println("1. Add Student Marks");
            System.out.println("2. Display All Student Marks & Averages");
            System.out.println("3. Subject-wise Analysis");
            System.out.println("4. Find Class Topper");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    displayAllStudents();
                    break;
                case 3:
                    subjectWiseAnalysis();
                    break;
                case 4:
                    findTopper();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }

    static void addStudent(Scanner sc) {
        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Maximum student limit reached.");
            return;
        }
        System.out.print("Enter student name: ");
        studentNames[studentCount] = sc.nextLine().trim();

        for (int j = 0; j < NUM_SUBJECTS; j++) {
            System.out.print("Enter marks for " + subjects[j] + " (0-100): ");
            int m = sc.nextInt();
            if (m < 0 || m > 100) {
                System.out.println("Invalid marks. Setting to 0.");
                m = 0;
            }
            marks[studentCount][j] = m;
        }
        sc.nextLine();
        studentCount++;
        System.out.println("Student record added.");
    }

    static void displayAllStudents() {
        if (studentCount == 0) {
            System.out.println("No student records available.");
            return;
        }
        System.out.println("\nName\t\tMath\tScience\tEnglish\tTotal\tAverage");
        for (int i = 0; i < studentCount; i++) {
            int total = 0;
            for (int j = 0; j < NUM_SUBJECTS; j++) {
                total += marks[i][j];
            }
            double avg = (double) total / NUM_SUBJECTS;
            System.out.printf("%-12s\t%d\t%d\t%d\t%d\t%.2f%n",
                    studentNames[i], marks[i][0], marks[i][1], marks[i][2], total, avg);
        }
    }

    static void subjectWiseAnalysis() {
        if (studentCount == 0) {
            System.out.println("No student records available.");
            return;
        }
        System.out.println("\nSubject-wise Analysis:");
        for (int j = 0; j < NUM_SUBJECTS; j++) {
            int sum = 0;
            int high = marks[0][j];
            int low = marks[0][j];
            for (int i = 0; i < studentCount; i++) {
                int m = marks[i][j];
                sum += m;
                if (m > high) high = m;
                if (m < low) low = m;
            }
            double avg = (double) sum / studentCount;
            System.out.printf("%-8s -> Avg: %.2f, Highest: %d, Lowest: %d%n",
                    subjects[j], avg, high, low);
        }
    }

    static void findTopper() {
        if (studentCount == 0) {
            System.out.println("No student records available.");
            return;
        }
        int topperIdx = 0;
        int highestTotal = -1;

        for (int i = 0; i < studentCount; i++) {
            int total = 0;
            for (int j = 0; j < NUM_SUBJECTS; j++) {
                total += marks[i][j];
            }
            if (total > highestTotal) {
                highestTotal = total;
                topperIdx = i;
            }
        }
        double avg = (double) highestTotal / NUM_SUBJECTS;
        System.out.printf("Class Topper: %s (Total: %d, Average: %.2f)%n",
                studentNames[topperIdx], highestTotal, avg);
    }
}
