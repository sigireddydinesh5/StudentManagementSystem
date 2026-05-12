package CRR_SMS;

import java.io.BufferedReader;

import java.io.FileReader;
import java.util.Scanner;

public class View_Student {
	
	public static void main(String[] args) {
		
		try {
		FileReader fr =new FileReader("StudentDetails.txt");
		BufferedReader br=new BufferedReader(fr);
	      Scanner sc=new Scanner(System.in);
	    
         
         
         
	       int i;
			while ((i = br.read()) != -1) {
				System.out.print((char) i);
			}
		
		

	   
	    
	   
	    
	     System.out.println("\nAll Records in File:");
	            String line;
	            while ((line = br.readLine()) != null) {
	                System.out.println(line);
	            }
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		}
	    
	} 
	    
	

    


