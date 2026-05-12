package CRR_SMS;

import java.util.Scanner;

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Login login = new AdminLogin();

        System.out.println("★★★ 🎓📚✏️🖊️📖📝 𝕎𝕖𝕝𝕔𝕠𝕞𝕖 𝕥𝕠 𝕊𝕥𝕦𝕕𝕖𝕟𝕥 𝕄𝕒𝕟𝕒𝕘𝕖𝕞𝕖𝕟𝕥 𝕊𝕪𝕤𝕥𝕖𝕞 📝📖🖊️✏️📚🎓 ★★★\\n");
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (!login.authenticate(username, password)) {
            System.out.println("Invalid Username or Password!");
            sc.close();
            return;
        }

        login.display();

        while (true) {
        	System.out.println("\n===== 📋 MENU =====");
        	System.out.println("1️⃣  📝 Register Student");
        	System.out.println("2️⃣  👥 View Students");
        	System.out.println("3️⃣  ✏️ Update Student");
        	System.out.println("4️⃣  🔍 Search Student By Id");
        	System.out.println("5️⃣  🚪 Exit");
        	System.out.print("👉 Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    StudentRegistration.main(null);
                    break;
                case 2:
                    View_Student.main(null); 
                    break;
                case 3:
                    UpdateStudent.main(null); 
                    break;
                case 4:
                	SearchStudentID.main(null);
                	break;
			case 5:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}

