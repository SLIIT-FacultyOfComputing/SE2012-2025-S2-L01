import java.util.Scanner;
public class Welcome{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter your First Name: ");
		String Fname = input.next();
		System.out.print("Enter your Last  Name: ");
		String Lname = input.next();
		System.out.println("Welcome to year 2 "+Fname+" "+Lname);
	}
}
