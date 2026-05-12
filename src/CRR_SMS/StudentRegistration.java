package CRR_SMS;

import java.io.*;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class StudentRegistration {
    public static void main(String[] args) {
        try {
            File file = new File("StudentDetails.txt");
            if (!file.exists()) {
                file.createNewFile();
            }

           
            int lastId = 0;
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.startsWith("ID:")) {
                        lastId = Integer.parseInt(line.split(":")[1].trim());
                    }
                }
            }

            Scanner sc = new Scanner(System.in);

            System.out.println("★★★ ➕ ADD STUDENT DETAILS ➕ ★★★\n");
            		

            int newId = ++lastId;
            System.out.println("ID:" + newId);

            System.out.print("Enter student name: ");
            String s1 = sc.nextLine();

            System.out.print("Enter age: ");
            int s2 = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter DateOfBirth (dd-MM-yyyy): ");
            String s3 = sc.nextLine();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate dob = LocalDate.parse(s3, formatter);

            System.out.print("Enter phone number: ");
            String s4 = sc.nextLine();
            if (!s4.matches("\\d{10}")) {
                System.out.println("Invalid Mobile Number! It must be exactly 10 digits.");
            }

            System.out.print("Enter Aadhar number: ");
            String s5 = sc.nextLine();
            if (!s5.matches("\\d{12}")) {
                System.out.println("Invalid Aadhar Number! It must be exactly 12 digits.");
            }

            System.out.print("Enter EmailId: ");
            String s6 = sc.nextLine();

            System.out.print("Enter Address: ");
            String s7 = sc.nextLine();

            System.out.print("Enter student FatherName: ");
            String s8 = sc.nextLine();

            System.out.print("Enter Father occupation: ");
            String s9 = sc.nextLine();

            String currentDateTime = java.time.LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
            	bw.write("┌───────────────────────────────┐\n");
            	bw.write("│        📋 Student Details      │\n");
            	bw.write("└───────────────────────────────┘\n");

                bw.write("ID:" + newId + "\n");
                bw.write("👤 Student Name: " + s1 + "\n");
                bw.write("🎂 Age: " + s2 + "\n");
                bw.write("📅 Date of Birth: " + dob.format(formatter) + "\n");
                bw.write("📞 Phone Number: " + s4 + "\n");
                bw.write("🪪 Aadhar Number: " + s5 + "\n");
                bw.write("📧 Email ID: " + s6 + "\n");
                bw.write("🏠 Address: " + s7 + "\n");
                bw.write("👨‍👦 Father’s Name: " + s8 + "\n");
                bw.write("💼 Father’s Occupation: " + s9 + "\n");
                bw.write("🕒 Record Added On: " + currentDateTime + "\n\n");

            }

            System.out.println("File is Uploaded");
            System.out.println("Data Stored.....");

          

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
