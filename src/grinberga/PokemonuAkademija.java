package grinberga;

import java.io.File;
import java.util.ArrayList;
import javax.swing.*;

public class PokemonuAkademija {

	public static void main(String[] args) {
		ImageIcon wp = Metodes.iestatitBildi("wavingPikachu.gif");
		ImageIcon cp = Metodes.iestatitBildi("confusedPikachu.gif");
		String[] lietotaji = {"Treneris", "Direktors", "Atcelt"};
		int l;
		boolean atrasts = false;
		String p, lvards, fNos = "treneri.ser";
		ArrayList<Treneris> tereneruSaraksts = new ArrayList<Treneris>();
		Treneris t = null;
		File file = new File(fNos);
		
		// Serializācija
		if(file.length() != 0) 
			tereneruSaraksts = Serializacija.Deserializet(fNos);
		
		JOptionPane.showMessageDialog(null, "Laipni lūgti Pokemonu akadēmijā!", 
				"Pokemonu akadēmija", JOptionPane.INFORMATION_MESSAGE, wp);
		
		// Ielikt iekš do-while cikla
		l = JOptionPane.showOptionDialog(null, "Kas Tu esi?", 
				"Pokemonu akadēmija", JOptionPane.DEFAULT_OPTION, 
				JOptionPane.QUESTION_MESSAGE, cp, lietotaji, lietotaji[0]);
		if (l == -1 || l == 2) {
			// break; // noņemt iekavas
		}
		
		if (l == 0) {
			// Lietotājs pieslēdzas sistēmai ar savu username un paroli
			boolean a = false;
			do {
				atrasts = false;
				String s = Metodes.pieslegsanas();
				if (!s.equals("-1")) {
					p = s.substring(0, s.indexOf("#"));
					lvards = s.substring(s.indexOf("#")+1, s.length());
						    
					for(int i=0; i<tereneruSaraksts.size(); i++) {
//						if(tereneruSaraksts.get(i).getUsername().equals(lvards) && 
//								tereneruSaraksts.get(i).getPassword().equals(p)) {
//							t = tereneruSaraksts.get(i);
							atrasts = true;
						}
					if(atrasts == false) 
						// sadPikachu.gif
						JOptionPane.showMessageDialog(null, "Lietotājvārds un/vai parole nepareizi!", 
								"Brīdinājums", JOptionPane.WARNING_MESSAGE);
				} else {
					a = true;
					break;
				}
		
					    
			} while(atrasts == false);
			
			if(a == false) {
				//GameActions.open(person, userList, fName);
			}
		

	}

}
}
