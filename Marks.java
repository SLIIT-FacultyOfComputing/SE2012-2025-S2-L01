import java.util.Scanner;

public class Marks {
    static final String[] SUBJECTS = {"Mathematics", "Chemistry", "Physics"};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int n = Integer.parseInt(scanner.nextLine().trim());

        int[][] marks = new int[n][3];
        boolean[] added = new boolean[n];

        printMenu();

        while (true) {
            System.out.print("\n> ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split("\\s+");
            String command = parts[0].toLowerCase();

            if (command.equals("exit")) {
                break;
            } else if (command.equals("menu")) {
                printMenu();
            } else if (command.equals("add")) {
                if (parts.length < 2) {
                    System.out.println("Usage: add [studentID]");
                    continue;
                }
                int id = Integer.parseInt(parts[1]);
                if (!validStudent(id, n)) {
                    continue;
                }
                for (int s = 0; s < 3; s++) {
                    System.out.print("Enter " + SUBJECTS[s] + " mark for student " + id + ": ");
                    marks[id - 1][s] = Integer.parseInt(scanner.nextLine().trim());
                }
                added[id - 1] = true;
                System.out.println("Marks added for student " + id + ".");
            } else if (command.equals("update")) {
                if (parts.length < 3) {
                    System.out.println("Usage: update [studentID] [subjectID]");
                    continue;
                }
                int id = Integer.parseInt(parts[1]);
                int subject = Integer.parseInt(parts[2]);
                if (!validStudent(id, n) || !validSubject(subject)) {
                    continue;
                }
                System.out.print("Enter new " + SUBJECTS[subject - 1] + " mark for student " + id + ": ");
                marks[id - 1][subject - 1] = Integer.parseInt(scanner.nextLine().trim());
                added[id - 1] = true;
                System.out.println("Mark updated.");
            } else if (command.equals("average_s")) {
                if (parts.length < 2) {
                    System.out.println("Usage: average_s [subjectID]");
                    continue;
                }
                int subject = Integer.parseInt(parts[1]);
                if (!validSubject(subject)) {
                    continue;
                }
                int total = 0;
                int count = 0;
                for (int i = 0; i < n; i++) {
                    if (added[i]) {
                        total += marks[i][subject - 1];
                        count++;
                    }
                }
                if (count == 0) {
                    System.out.println("No marks entered yet.");
                } else {
                    System.out.printf("Average for %s: %.2f%n", SUBJECTS[subject - 1], (double) total / count);
                }
            } else if (command.equals("average")) {
                if (parts.length < 2) {
                    System.out.println("Usage: average [studentID]");
                    continue;
                }
                int id = Integer.parseInt(parts[1]);
                if (!validStudent(id, n)) {
                    continue;
                }
                if (!added[id - 1]) {
                    System.out.println("No marks entered for student " + id + ".");
                    continue;
                }
                int total = marks[id - 1][0] + marks[id - 1][1] + marks[id - 1][2];
                System.out.printf("Average for student %d: %.2f%n", id, total / 3.0);
            } else if (command.equals("total")) {
                if (parts.length < 2) {
                    System.out.println("Usage: total [studentID]");
                    continue;
                }
                int id = Integer.parseInt(parts[1]);
                if (!validStudent(id, n)) {
                    continue;
                }
                if (!added[id - 1]) {
                    System.out.println("No marks entered for student " + id + ".");
                    continue;
                }
                int total = marks[id - 1][0] + marks[id - 1][1] + marks[id - 1][2];
                System.out.println("Total mark for student " + id + ": " + total);
            } else if (command.equals("grades")) {
                printGrades(marks, added, n);
            } else {
                System.out.println("Unknown command. Type 'menu' to see the options.");
            }
        }

        scanner.close();
    }

    static void printMenu() {
        System.out.println("Available commands:");
        System.out.println("  add [studentID]              - add marks for a student");
        System.out.println("  update [studentID] [subjectID] - update one subject mark");
        System.out.println("  average_s [subjectID]        - average of a subject");
        System.out.println("  average [studentID]          - average of a student");
        System.out.println("  total [studentID]            - total mark of a student");
        System.out.println("  grades                       - show grade summary");
        System.out.println("  menu                         - show this menu");
        System.out.println("  exit                         - quit the program");
    }

    static boolean validStudent(int id, int n) {
        if (id < 1 || id > n) {
            System.out.println("Invalid student ID. Enter a value from 1 to " + n + ".");
            return false;
        }
        return true;
    }

    static boolean validSubject(int subject) {
        if (subject < 1 || subject > 3) {
            System.out.println("Invalid subject ID. Enter 1 (Mathematics), 2 (Chemistry) or 3 (Physics).");
            return false;
        }
        return true;
    }

    static String grade(int score) {
        if (score >= 90) {
            return "Grade A";
        } else if (score >= 80) {
            return "Grade B";
        } else if (score >= 70) {
            return "Grade C";
        } else if (score >= 60) {
            return "Grade D";
        } else {
            return "Fail";
        }
    }

    static void printGrades(int[][] marks, boolean[] added, int n) {
        System.out.printf("%-10s %-15s %-15s %-15s%n", "Student", SUBJECTS[0], SUBJECTS[1], SUBJECTS[2]);
        for (int i = 0; i < n; i++) {
            if (!added[i]) {
                continue;
            }
            System.out.printf("%-10d %-15s %-15s %-15s%n",
                    i + 1, grade(marks[i][0]), grade(marks[i][1]), grade(marks[i][2]));
        }
    }
}
