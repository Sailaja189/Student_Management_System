import java.util.Scanner;
import service.StuService;
import users.Admin;
import users.NUser;

public class Main {
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		StuService sts = new StuService();
		int ch;
		
		do {
			System.out.println("\n ******** LOGIN MENU ************");
			System.out.println("1. Admin");
			System.out.println("2. User");
			System.out.println("3. Exit");
			
			System.out.println("Enter you choice: ");
			ch = sc.nextInt();
			
			switch(ch) {
			case 1:
				Admin ad = new Admin("Shailu");
				ad.role();
				
				int adch=0;
				do {
					System.out.println("\n ********** ADMIN - MENU **********");
					System.out.println("1.Add Student");
					System.out.println("2.View Student");
					System.out.println("3.Update Student");
					System.out.println("4.Delete Student");
					System.out.println("5.Logout");
					
					System.out.println("Enter your Choices: ");
					adch = sc.nextInt();
					
					switch(adch) {
					case 1: sts.AddStudent();
						break;
					case 2:
						sts.ViewStudent();
						break;
					case 3:
						sts.UpdateStudent();
						break;
					case 4:
						sts.DeleteStudent();
						break;
					case 5:
						System.out.println("ADMIN LOGOUT \n ===========================");
						break;
					default: 
						System.out.println("Invalid Choice");
					}
				}
				while(adch!=5);
					break;
					
			case 2:
				NUser nu = new NUser("Guests");
				nu.role();
				
				int uch;
				
				do {
					System.out.println("\n ****** USER MENU ******");
					System.out.println("1. View Student");
					System.out.println("2. Logout");
					
					System.out.println("Enter the Choice");
					uch = sc.nextInt();
					
					switch(uch) {
					case 1:
						sts.ViewStudent();
						break;
					case 2:
						System.out.println("USER LOGOUT \n ====================");
						break;
					default: System.out.println("Invalid Choice");
					}
					
				}
				while(uch!=2); 
					break;
				
			case 3:
				System.out.println("<=====**# THANK YOU #**=====>");
				break;
			default: System.out.println("Invalid Choices");
			}
		}
		while(ch!=3);
		sc.close();
	}
}
