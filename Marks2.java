import java.util.Scanner;
public class Marks2 {
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.print("Enter number of students: ");
int n = sc.nextInt();
int[][] marks = new int[n][3];
System.out.println("Enter marks of the students");
for(int i = 0; i < n; i++){
System.out.println("Student ID: " + (i + 1));
System.out.print("Math marks: ");
marks[i][0] = sc.nextInt();
System.out.print("Chemistry mark: ");
marks[i][1] = sc.nextInt();
System.out.print("Physics Mark: ");
marks[i][2] = sc.nextInt();
}
int choice;
do {
System.out.println("\n1. Update Mark");
System.out.println("2. Subject Average");
System.out.println("3. Student Average");
System.out.println("4. Total Marks");
System.out.println("5. Display Grades");
System.out.println("6. Exit");
System.out.print("Enter choice: ");
choice = sc.nextInt();
switch (choice) {
case 1:
System.out.print("Student ID: ");
int sid = sc.nextInt();
System.out.print("Subject ID (1-3): ");
int sub = sc.nextInt();
System.out.print("New Mark: ");
marks[sid - 1][sub - 1] = sc.nextInt();
break;
case 2:
System.out.print("Subject ID (1-3): ");
sub = sc.nextInt();
double sum = 0;
for (int i = 0; i < n; i++) {
sum += marks[i][sub - 1];
}
System.out.println("Subject Average = " + (sum / n));
break;
case 3:
System.out.print("Student ID: ");
sid = sc.nextInt();
double avg = (marks[sid - 1][0] + marks[sid - 1][1] + marks[sid - 1][2]) / 3.0;
System.out.println("Student Average = " + avg);
break;
case 4:
System.out.print("Student ID: ");
sid = sc.nextInt();
int total = marks[sid - 1][0]
+ marks[sid - 1][1]
+ marks[sid - 1][2];
System.out.println("Total Marks = " + total);
break;
case 5:
System.out.println("\nStudent\tmath\tchemistry\tPhysics");
for (int i = 0; i < n; i++) {
System.out.print((i + 1) + "\t");
// Math
if (marks[i][0] >= 90)
System.out.print("A\t");
else if (marks[i][0] >= 80)
System.out.print("B\t");
else if (marks[i][0] >= 70)
System.out.print("C\t");
else if (marks[i][0] >= 60)
System.out.print("D\t");
else
System.out.print("Fail\t");
// Chemistry
if (marks[i][1] >= 90)
System.out.print("A\t\t");
else if (marks[i][1] >= 80)
System.out.print("B\t\t");
else if (marks[i][1] >= 70)
System.out.print("C\t\t");
else if (marks[i][1] >= 60)
System.out.print("D\t\t");
else
System.out.print("Fail\t\t");
// Physics
if (marks[i][2] >= 90)
System.out.print("A");
else if (marks[i][2] >= 80)
System.out.print("B");
else if (marks[i][2] >= 70)
System.out.print("C");
else if (marks[i][2] >= 60)
System.out.print("D");
else
System.out.print("Fail");
System.out.println();
}
break;
case 6:
System.out.println("Program ended");
break;
default:
System.out.println("Invalid choice");
}
} while (choice != 6);
sc.close();
}
}