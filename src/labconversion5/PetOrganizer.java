package labconversion5;

//Sky Gunn
//CIS180
//April,12,2021
//Descrption: Uses try and catch to grab exceptions and uses the scanner in to read files index instead of using the system.out.println();
import java.util.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
public class PetOrganizer {

	public static void main(String[] args) throws IOException {
		
		
		String PetsName; // create string for pets name
		int PetsAge;     // declare theta pets age will be a intger not a string 
		String PetsType;  // state that petstype will be a string 
		String PetsOwnername; // state that Petsownername will be a string 
		Pet p1 = new Pet();   // creates pet 1
		Pet p2 = new Pet();   // creates pet 2
		Pet p3 = new Pet();   // creates pet 3

		File inputFile = new File ("C:\\Users\\Sky-M\\eclipse-workspace\\labconversion5\\src\\petnames.txt"); // Use Fileinput to ope file petnames.txt
		
		Scanner in; // Use Scanner for pathing file
		try {       // use try and catch to 
			in = new Scanner (inputFile);
			
			FileWriter samFile = new FileWriter("C:\\Users\\Sky-M\\eclipse-workspace\\labconversion5\\src\\output.txt"); // use file output to wrte to the output.txt file"
			
			
			
			samFile.write("What is the pets name?\n");  // replacing system.out.println(); for the file name instead for each pets name and age/ also reads what is inside the file samFile instead. 
			PetsName = in.next() + in.nextLine();
			p1.setPetName(PetsName);
			
			samFile.write("What is the pets age?\n");
			PetsAge = in.nextInt();
			p1.setPetAge(PetsAge);
			
			samFile.write("What is the pets Type?\n");
			PetsType = in.next() + in.nextLine();
			p1.setPetType(PetsType);
			
			
			samFile.write("What is the Pets Owner name?\n");
			
			PetsOwnername = in.next() + in.nextLine();
			p1.setPetOwner(PetsOwnername);


			

			samFile.write("What is the pets name?\n");
			PetsName = in.next() + in.nextLine();
			p2.setPetName(PetsName);
				
			samFile.write("What is the pets age?\n");
			PetsAge = in.nextInt();
			p2.setPetAge(PetsAge);
			
			samFile.write("What is the pets Type?\n");
			PetsType = in.next() + in.nextLine();
			p2.setPetType(PetsType);
			
			samFile.write("What is the Pets Owner name?\n");
			PetsOwnername = in.next() + in.nextLine();
			p2.setPetOwner(PetsOwnername);
			
			
			samFile.write("What is the pets name?\n");
			PetsName = in.next() + in.nextLine();
			p3.setPetName(PetsName);
				
			samFile.write("What is the pets age?\n");
			PetsAge = in.nextInt();
			p3.setPetAge(PetsAge);
			
			samFile.write("What is the pets Type?\n");
			PetsType = in.next() + in.nextLine();
			p3.setPetType(PetsType);
			
			samFile.write("What is the Pets Owner name?\n");
			PetsOwnername = in.next() + in.nextLine();
			p3.setPetOwner(PetsOwnername);

			
			
			
		
			samFile.write("Pet 1\n");
			samFile.write("Pet Name: "+p1.getPetName()+"\n");
			samFile.write("Type:" +p1.getPetType()+"\n");
			samFile.write("Age:" +p1.getPetAge()+"\n");
			samFile.write("Owners Name: "+p1.getPetOwner()+"\n");
			
			samFile.write("Pet 2\n");
			samFile.write("Pet Name:"+p2.getPetName()+"\n");
			samFile.write("Type:" +p2.getPetType()+"\n");
			samFile.write("Age:" +p2.getPetAge()+"\n");
			samFile.write("Owners Name: "+p2.getPetOwner()+"\n");
			
			samFile.write("Pet 3\n");
			samFile.write("Pet Name:"+p3.getPetName()+"\n");
			samFile.write("Type:" +p3.getPetType()+"\n");
			samFile.write("Age:" +p3.getPetAge()+"\n");
			samFile.write("Owners Name: "+p3.getPetOwner()+"\n");
			
			
			
			in.close();
			samFile.close();
		}catch(FileNotFoundException e) {                      // will catch excpetions and instead print out the systm.out.println(); instead
			System.out.println("Input File has not been found, Try again");
		} catch (IOException e) {
			System.out.println("Outfile has not been found/Created");
		} 
		 
		
		
		
	}

}
