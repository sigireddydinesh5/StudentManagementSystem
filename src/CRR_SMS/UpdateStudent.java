package CRR_SMS;

import java.io.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class UpdateStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

        System.out.println("★★★ ✏️ UPDATE STUDENT DETAILS ✏️ ★★★\n");
        		
        System.out.print("Enter Student ID to update: ");
        int updateId = sc.nextInt();
        sc.nextLine(); 

        File file = new File("StudentDetails.txt");
        List<String> lines = new ArrayList<>();
        boolean found = false;

        
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).startsWith("ID:" + updateId))
         
            	{
            
                found = true;
                System.out.println("Enter fields to update (comma separated).");
                System.out.println("Options: 👤 name, 🎂 age, 📅 dob, 📞 phone, 🪪 aadhar, 📧 email, 🏠 address, 👨‍👦 fathername, 💼 occupation\n");
                String[] choices = sc.nextLine().toLowerCase().split(",");
                Set<String> choiceSet = new HashSet<>();
                for (String c : choices) choiceSet.add(c.trim());

                
                for (int j = i + 1; j < lines.size() && !lines.get(j).trim().isEmpty(); j++) {
                    String updatedLine = lines.get(j);

                    if (choiceSet.contains("name") && updatedLine.startsWith("👤 Student Name:"))  {
                        System.out.print("Enter new name: ");
                        updatedLine = "Student Name:" + sc.nextLine();
                    } else if (choiceSet.contains("age") && updatedLine.startsWith("🎂 Age:")) {
                        System.out.print("Enter new age: ");
                        updatedLine = "Age:" + sc.nextInt();
                        sc.nextLine();
                    } else if (choiceSet.contains("dob") && updatedLine.startsWith("📅 Date of Birth:")) {
                        System.out.print("Enter new DOB (dd-MM-yyyy): ");
                        updatedLine = "DateOfBirth:" + sc.nextLine();
                    } else if (choiceSet.contains("phone") && updatedLine.startsWith("📞 Phone Number:")) {
                        System.out.print("Enter new phone: ");
                           } else if (choiceSet.contains("aadhar") && updatedLine.startsWith("🪪 Aadhar Number:")) {
                        System.out.print("Enter new Aadhar: ");
                        updatedLine = "Aadhar number:" + sc.nextLine();
                    } else if (choiceSet.contains("email") && updatedLine.startsWith("📧 Email ID:")) {
                        System.out.print("Enter new Email: ");
                        updatedLine = "EmailId:" + sc.nextLine();
                    } else if (choiceSet.contains("address") && updatedLine.startsWith("🏠 Address:")) {
                        System.out.print("Enter new Address: ");
                        updatedLine = "Address:" + sc.nextLine();
                    } else if (choiceSet.contains("fathername") && updatedLine.startsWith("👨‍👦 Father’s Name:")) {
                        System.out.print("Enter new Father Name: ");
                        updatedLine = "Student FatherName:" + sc.nextLine();
                    } else if (choiceSet.contains("occupation") && updatedLine.startsWith("💼 Father’s Occupation:")) {
                        System.out.print("Enter new Occupation: ");
                        updatedLine = "Father occupation:" + sc.nextLine();
                    }

                    lines.set(j, updatedLine);
                }
            	
               
                LocalDateTime now = LocalDateTime.now();
                String currentDateTime = now.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
                lines.add(i + 1, "Record Updated On:" + currentDateTime);
                break;
            }
        }

       
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (found) {
            System.out.println("Student record updated successfully!");
            System.out.println("Update saved permanently in text.txt!");
        } else {
            System.out.println("Student ID not found!");
        }

       
    }
}
