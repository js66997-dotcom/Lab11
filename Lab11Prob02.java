import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/**
 * File: Lab11Prob02
 * Class: CSCI 1302
 * Author: Jamari Sharp, Ulyses Ponces, Nico Cifrodello
 * Created On: Nov. 14, 2025
 * Last Modified: Nov. 14, 2025
 * Description: Create Person Class along with Prob02
 */

public class Lab11Prob02 {
	
	public static void main(String[] args) {

		// create arrayList
		ArrayList<Person> pList = new ArrayList<>();

		// try-block for input stream
		try (DataInputStream input = new DataInputStream(new FileInputStream("src/people.dat"));
		) {
			// Create while loop to read input data
			while (true) {
				pList.add(new Person(input.readInt(),input.readUTF(),input.readUTF(), input.readInt(), input.readDouble()));
			}

		} catch (EOFException eof) {
			System.out.println("end of file");
		} catch (Exception e) {
			e.printStackTrace();
		}

		Collections.sort(pList);
		
		for (int i = 0; i < pList.size(); i++) {
			System.out.println(pList.get(i));
		}
		try (
		DataOutputStream output = new DataOutputStream(new FileOutputStream("src/people-copy.dat"));
				){
		for (int i = 0; i < pList.size(); i++) {
			output.writeInt(pList.get(i).getAge());
			output.writeUTF(pList.get(i).getName());
			output.writeUTF(pList.get(i).getAddress());
			output.writeInt(pList.get(i).getZip());
			output.writeDouble(pList.get(i).getSalaries());
		
		}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}	
	
}

