import java.util.Scanner;

/**
 * Project 2 — Student Grade Calculator
 * DecodeLabs Industrial Training Kit | Java Programming
 *
 * Goal: calculate total marks, average percentage, and grade of a student
 * across multiple subjects.
 *
 * Architecture (IPO Model):
 *   Phase I   - Input    : Scanner (robust line-based parsing, no buffer trap)
 *   Phase II  - Process  : Accumulator loop -> type-cast average -> logic ladder
 *   Phase III - Output   : printf with clean, fixed-precision formatting
 */
public class decodelabs_java_P2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Student Grade Calculator =====");

        // ---- Phase I: Input (The Gatekeeper) ----
        int numberOfSubjects = readValidInt(sc, "Enter number of subjects: ", 1, 50);

        int[] marks = new int[numberOfSubjects];
        int totalMarks = 0; // Gear 1: Accumulator, starts at 0

        for (int i = 0; i < numberOfSubjects; i++) {
            int mark = readValidInt(
                    sc,
                    "Enter marks for Subject " + (i + 1) + " (0-100): ",
                    0,
                    100
            );
            marks[i] = mark;
            totalMarks += mark; // accumulate — same logic whether there are 3 subjects or 300
        }

        // ---- Phase II: Process (The Engine Room) ----

        // Gear 2: Calculation — explicit cast to double BEFORE dividing,
        // otherwise Java's integer division truncates (e.g. 269/3 -> 89, not 89.67)
        double averagePercentage = (double) totalMarks / numberOfSubjects;

        // Gear 3: Logic Ladder — strictest condition checked first
        char grade = assignGrade(averagePercentage);

        // ---- Phase III: Output (The Presentation Layer) ----
        displayReport(marks, totalMarks, averagePercentage, grade);

        sc.close();
    }

    /**
     * Reads one line of input and parses it as an integer, re-prompting until
     * the value is both numeric and within [min, max]. Validation happens
     * BEFORE the value is used anywhere else in the program (defensive
     * programming — never trust raw input).
     *
     * Uses sc.nextLine() + Integer.parseInt() rather than sc.nextInt(),
     * which sidesteps the classic Scanner "leftover newline" buffer trap.
     */
    private static int readValidInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();

            try {
                int value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println(
                            "  -> Invalid: must be between " + min + " and " + max + ". Try again."
                    );
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("  -> Invalid: please enter a whole number.");
            }
        }
    }

    /**
     * Maps an average percentage to a letter grade.
     * Order matters: the highest threshold must be checked first, otherwise
     * a 95% would incorrectly match a lower bucket on the way down.
     */
    private static char assignGrade(double averagePercentage) {
        if (averagePercentage >= 90) {
            return 'A';
        } else if (averagePercentage >= 80) {
            return 'B';
        } else if (averagePercentage >= 70) {
            return 'C';
        } else if (averagePercentage >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    /**
     * Prints a clean, formatted report. Accuracy in calculation means
     * nothing if the presentation is sloppy — printf keeps the average
     * locked to 2 decimal places instead of a long, ugly double.
     */
    private static void displayReport(int[] marks, int totalMarks,
                                       double averagePercentage, char grade) {
        System.out.println();
        System.out.println("========== GRADE REPORT ==========");
        for (int i = 0; i < marks.length; i++) {
            System.out.printf("Subject %d: %d / 100%n", (i + 1), marks[i]);
        }
        System.out.println("-----------------------------------");
        System.out.printf("Total Marks       : %d / %d%n", totalMarks, marks.length * 100);
        System.out.printf("Average Percentage: %.2f%%%n", averagePercentage);
        System.out.printf("Final Grade       : %s%n", grade);
        System.out.println("===================================");
    }
}