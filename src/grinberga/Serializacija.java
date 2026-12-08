package grinberga;

import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Serializacija {
	static void Serializet(Treneris[] studentuMas, String fNosaukums) {
		try {
			FileOutputStream fos = new FileOutputStream(fNosaukums);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(studentuMas);
			oos.close();
		} catch(FileNotFoundException e) {
			JOptionPane.showMessageDialog(null, "Netika atrasts fails!", 
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		} catch (IOException io) {
			JOptionPane.showMessageDialog(null, "Kļūda serializējot datus!\n"+io, 
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	@SuppressWarnings("unchecked")
	static ArrayList<Treneris> Deserializet(String fNos) {
		ArrayList<Treneris> userList = new ArrayList<Treneris>();
		try {
			FileInputStream fis = new FileInputStream(fNos);
			ObjectInputStream ois = new ObjectInputStream(fis);
			userList = (ArrayList<Treneris>) ois.readObject();
			ois.close();
		} catch(IOException io) {
			JOptionPane.showMessageDialog(null, "Kļūda nolasot datus!", 
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		} catch(ClassNotFoundException c) {
			JOptionPane.showMessageDialog(null, "Netika atrasta klase!", 
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		}
		
		return userList;
	}
}
