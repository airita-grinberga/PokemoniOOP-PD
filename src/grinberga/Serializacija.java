package grinberga;

import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Serializacija {
	static void Serializet(ArrayList<Treneris> treneruSaraksts, String fNos) {
		try {
			FileOutputStream fos = new FileOutputStream(fNos);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(treneruSaraksts);
			oos.close();
		} catch(FileNotFoundException e) {
			JOptionPane.showMessageDialog(null, "Fails ir pazudis!", 
					"Pokemonu akadēmija - kļūda", JOptionPane.ERROR_MESSAGE, PokemonuAkademija.cryp);
		} catch (IOException io) {
			JOptionPane.showMessageDialog(null, "Kļūda serializējot datus!\n"+io, 
					"Pokemonu akadēmija - kļūda", JOptionPane.ERROR_MESSAGE, PokemonuAkademija.cryp);
		}
	}
	
	@SuppressWarnings("unchecked")
	static ArrayList<Treneris> Deserializet(String fNos) {
		ArrayList<Treneris> treneruSaraksts = new ArrayList<Treneris>();
		try {
			FileInputStream fis = new FileInputStream(fNos);
			ObjectInputStream ois = new ObjectInputStream(fis);
			treneruSaraksts = (ArrayList<Treneris>) ois.readObject();
			ois.close();
		} catch(IOException io) {
			JOptionPane.showMessageDialog(null, "Kļūda nolasot datus!", 
					"Pokemonu akadēmija - kļūda", JOptionPane.ERROR_MESSAGE, PokemonuAkademija.cryp);
		} catch(ClassNotFoundException c) {
			JOptionPane.showMessageDialog(null, "Klase ir pazudusi!", 
					"Pokemonu akadēmija - kļūda", JOptionPane.ERROR_MESSAGE, PokemonuAkademija.cryp);
		}
		
		return treneruSaraksts;
	}
}
