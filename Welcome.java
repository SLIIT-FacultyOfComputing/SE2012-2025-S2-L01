import java.util.Scanner;
public class Welcome {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter First Name: ");
String FirstName = sc.nextLine();
System.out.println("Enter Last Name: ");
String LastName = sc.nextLine();
System.out.println("Welcome to the Second Year " + FirstName + " " +
LastName);
}
}