package grinberga;

import java.io.File;
import java.util.ArrayList;
import javax.swing.*;

public class PokemonuAkademija {
	//Dažādu gifu iestatīšana - citas klases tiem arī var piekļūt
	public static ImageIcon wp = Metodes.iestatitBildi("wavingPikachu.gif");
	public static ImageIcon cp = Metodes.iestatitBildi("confusedPikachu.gif");
	public static ImageIcon cp2 = Metodes.iestatitBildi("confusedPokemon2.gif");
	public static ImageIcon ep = Metodes.iestatitBildi("energeticPikachu.gif");
	public static ImageIcon sp = Metodes.iestatitBildi("sadPikachu.gif");
	public static ImageIcon hp = Metodes.iestatitBildi("happyPokemon.gif");
	public static ImageIcon cryp = Metodes.iestatitBildi("cryingPokemon.gif");
	public static ImageIcon tp = Metodes.iestatitBildi("tiredPikachu.gif");

	public static void main(String[] args) {
		String[] lietotaji = {"Treneris", "Direktors", "Atcelt"};
		int l;
		boolean atrasts = false, a = false;;
		String p, lvards, fNos = "treneri.ser";
		ArrayList<Treneris> treneruSaraksts = new ArrayList<Treneris>();
		File file = new File(fNos);
		
		// Deserializācija
		if(file.length() != 0) 
			treneruSaraksts = Serializacija.Deserializet(fNos);
		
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
				Treneris t = new Treneris();
				a = false;
				int np = 0;
				do {
					atrasts = false;
					String s = Metodes.pieslegsanas();
					if (!s.equals("-1")) {
						p = s.substring(0, s.indexOf("#"));
						lvards = s.substring(s.indexOf("#")+1, s.length());
							    
						for(int i=0; i<treneruSaraksts.size(); i++) {
							if(treneruSaraksts.get(i).getLvards().equals(lvards) && 
									treneruSaraksts.get(i).getParole().equals(p)) {
								t = treneruSaraksts.get(i);
								atrasts = true;
								break;
							}	
						}
						
						if (np == 3) {
							JOptionPane.showMessageDialog(null, "Izskatās, ka neesi reģistrēts Pokemonu akadēmijā!"
									+ "\n\n\nSazinies ar direktoru: +371 20000000", 
									"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, sp);
							a = true;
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
					TreneraPanelis.izvele(t);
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
							 
						// NOMAINĪT PAROLI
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
						    
				} while(!lvards.equals("esesmudirektors") || !p.equals("qwerty"));
				if(a == false) 
					Direktors.direktoraPanelis(treneruSaraksts, fNos);
				
			}
		} while(l != -1 || l != 2);
		
		//Serializācija
		Serializacija.Serializet(treneruSaraksts, fNos);
	}
}
