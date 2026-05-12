package CRR_SMS;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class SearchStudentID {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("★★★ 🔍 SEARCH STUDENT BY ID ★★★\n");
        		
        try {
            FileReader fr = new FileReader("StudentDetails.txt");
            BufferedReader br = new BufferedReader(fr);
            
            System.out.println("Enter ID to search student:");
            int ID = sc.nextInt();

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                if (line.equals("ID:" + ID)) {
                    System.out.println("Student found!");
                    System.out.println(line);

                    
                    while ((line = br.readLine()) != null && !line.startsWith(("✨📚 ===== Student Details ===== 📚✨\n"))) {
                        System.out.println(line);
                    }

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Student Not Found");
            }

            br.close();
            fr.close();
           

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
