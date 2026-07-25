import java.util.Scanner;
public class Marks{
	public static void main(String[] args){
		int StudentID;
		int CourseID;
		
		Scanner input = new Scanner(System.in);
		System.out.print("Number of students: ");
		int Count = input.nextInt();
		int[][] StudentMarks  = new int[Count][4];
		//--------------------MENU------------------------------------------
		System.out.println("-------Menu-------\n");
		System.out.println("1.Add Student Info");
		System.out.println("2.Update student info");
		System.out.println("3.Average of student marks");
		System.out.println("4.Average of Subject marks");
		System.out.println("5.Total Marks of a student");
		System.out.println("6.Display Grade summary");
		System.out.println("7.End Program\n");
		
		System.out.print("Enter Your Choice : ");
		int choice = input.nextInt();
		//-----------------Switch-----------------------------------------
		while( choice!= 7){
			switch (choice){
				case 1:
					for(int i = 0;i<Count;i++){
						System.out.print("Enter the Student ID: ");
						StudentID = input.nextInt();
						StudentMarks[i][0] = StudentID;
						for(int j = 1;j<4;j++){
							System.out.print("Enter the Marks for Subject"+j+": ");
							StudentMarks[i][j] = input.nextInt();
						}
					}
				break;
				case 2:
					System.out.print("Enter the Student ID you need to update: ");
					StudentID = input.nextInt();
					System.out.print("Enter the CourseID: ");
					CourseID = input.nextInt();
					for(int i = 0;i<Count;i++){
						if(StudentMarks[i][0]==StudentID){
							System.out.print("Enter New Marks for Subject "+CourseID+": ");
							StudentMarks[i][CourseID] = input.nextInt();
							break;
						}
					}
				break;
				case 3:
					System.out.print("Enter the Student ID For Averge: ");
					StudentID = input.nextInt();
					int Studtotal = 0;
					float StudAverage = 0;
					for(int i = 0;i<Count;i++){
						if(StudentMarks[i][0]==StudentID){
							for(int j = 1;j<4;j++){
								Studtotal = Studtotal + StudentMarks[i][j];
							}
							StudAverage = Studtotal/3.0f;
							break;
						}
					}
					System.out.println("Average of Student "+StudentID+" is "+StudAverage);
				break;
				case 4:
					System.out.print("Enter the Course ID For Averge: ");
					CourseID = input.nextInt();
					int Subtotal = 0;
					float Subaverage  = 0;
					for(int i = 0;i<Count;i++){
						Subtotal = Subtotal+StudentMarks[i][CourseID];
						Subaverage = Subtotal/3.0f;
					}
					System.out.println("Average of Course "+CourseID+" is "+Subaverage);
				break;
				case 5:
					int Total = 0;
					System.out.print("Enter the Student ID For Total: ");
					StudentID = input.nextInt();
					for(int i = 0;i<Count;i++){
						if(StudentMarks[i][0]==StudentID){
							for(int j = 1;j<4;j++){
								Total = Total + StudentMarks[i][j];
							}
							break;
						}
					}
					System.out.print("Total of Student "+StudentID+" is "+Total);
				break;
				case 6:
				System.out.println("Student ID | Subject 1 | Subject 2 | Subject 3");
				System.out.println();
				for(int i = 0;i<Count;i++){
					System.out.print(StudentMarks[i][0]+"\t");
					for(int j = 1;j<4;j++){
						if (StudentMarks[i][j] >= 90){
							System.out.print("     A Grade");
						}else if(StudentMarks[i][j] >= 80){
							System.out.print("     B Grade");
						}else if(StudentMarks[i][j] >= 70){
							System.out.print("     C Grade");
						}else if(StudentMarks[i][j] >= 60){
							System.out.print("     D Grade");
						}else{
							System.out.print("     F Grade");
						}
					}
					System.out.println();
				}
				break;
			}
			System.out.print("Enter Your Choice : ");
			choice = input.nextInt();
		}
		//-------------------------------------------------------------------------------
	}
}