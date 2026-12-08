package grinberga;

import java.io.File;
import java.util.ArrayList;
import javax.swing.*;

public class PokemonuAkademija {

	public static void main(String[] args) {
		//Dažādu gifu iestatīšana
		ImageIcon wp = Metodes.iestatitBildi("wavingPikachu.gif");
		ImageIcon cp = Metodes.iestatitBildi("confusedPikachu.gif");
		ImageIcon sp = Metodes.iestatitBildi("sadPikachu.gif");
		ImageIcon hp = Metodes.iestatitBildi("happyPokemon.gif");
		
		String[] lietotaji = {"Treneris", "Direktors", "Atcelt"};
		int l;
		boolean atrasts = false, a = false;;
		String p, lvards, fNos = "treneri.ser";
		ArrayList<Treneris> tereneruSaraksts = new ArrayList<Treneris>();
		File file = new File(fNos);
		
		// Deserializācija
		if(file.length() != 0) 
			tereneruSaraksts = Serializacija.Deserializet(fNos);
		
		JOptionPane.showMessageDialog(null, "Laipni lūgti Pokemonu akadēmijā!", 
				"Pokemonu akadēmija", JOptionPane.INFORMATION_MESSAGE, wp);
		
		do {
			l = JOptionPane.showOptionDialog(null, "Kas Tu esi?", 
					"Pokemonu akadēmija", JOptionPane.DEFAULT_OPTION, 
					JOptionPane.QUESTION_MESSAGE, cp, lietotaji, lietotaji[0]);
			if (l == -1 || l == 2) 
				break;
			
			
			if (l == 0) {
				// Treneris pieslēdzas sistēmai ar savu username un paroli
				a = false;
				int np = 0;
				do {
					atrasts = false;
					String s = Metodes.pieslegsanas();
					if (!s.equals("-1")) {
						p = s.substring(0, s.indexOf("#"));
						lvards = s.substring(s.indexOf("#")+1, s.length());
							    
						for(int i=0; i<tereneruSaraksts.size(); i++) {
//							if(tereneruSaraksts.get(i).getUsername().equals(lvards) && 
//									tereneruSaraksts.get(i).getPassword().equals(p)) {
//								t = tereneruSaraksts.get(i);
								atrasts = true;
							}
						
						if (np == 3) {
							JOptionPane.showMessageDialog(null, "Izskatās, ka neesi reģistrēts Pokemonu akadēmijā!"
									+ "\n\n\nSazinies ar direktoru: +371 20000000", 
									"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, sp);
							break;
						} else if (atrasts == false) {
							JOptionPane.showMessageDialog(null, "Lietotājvārds un/vai parole nepareizi!", 
									"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, sp);
							np++;
						}
						
					} else {
						a = true;
						break;
					}
			
						    
				} while(atrasts == false);
				
				if(a == false) {
					//TreneraPanelis.izvele();
				}
			} else if(l == 1) {
				// Direktora pieslēgšanās funkkcionalitāte
				a = false;
				do {
					atrasts = false;
					String s = Metodes.pieslegsanas();
					if(!s.equals("-1")) {
						p = s.substring(0, s.indexOf("#"));
						lvards = s.substring(s.indexOf("#")+1, s.length());
							    
						if(lvards.equals("esesmudirektors") && p.equals("qwerty"))
							JOptionPane.showMessageDialog(null, "Pieslēgšanās vieksmīga!", 
									"Pokemonu akadēmija - paziņojums", JOptionPane.INFORMATION_MESSAGE, hp);
						else
							JOptionPane.showMessageDialog(null, "Lietotājvārds un/vai parole nepareizi!", 
									"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, sp);
					} else {
						a = true;
						break;
					}
						    
				} while(!lvards.equals("admin") || !p.equals("admin123"));
				if(a == false) {
					//Direktors.direktoraPanelis(userList);
				}
			}
		} while(l != -1 || l != 2);
		
		//Serializācija
	}
}
