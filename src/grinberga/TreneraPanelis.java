package grinberga;

import java.util.ArrayList;

import javax.swing.JOptionPane;

public class TreneraPanelis {
	static void izvele(Treneris treneris) {
		String darbiba;
		String[] darbibas = {"Apsaktīt savus pokemonus (skolēnus)", "Rīkot treniņcīņu", "Trenēt pokemonu",
				"Dziedēt pokemonu", "Attīstīt pokemonu", "Atslēgties"};
		ArrayList<Pokemons> pokemoni = new ArrayList<Pokemons>();
		do {
			darbiba = (String) JOptionPane.showInputDialog(null, "Izvēlies darbību:",
					"Pokemonu akadēmija - trenera panelis", 
					JOptionPane.QUESTION_MESSAGE, null, darbibas, darbibas[0]);
			if (darbiba == null)
				darbiba = "Atslēgties";
			
			switch(darbiba) {
			case "Apsaktīt savus pokemonus (skolēnus)" :
				pokemoni = null;
				pokemoni = treneris.getPokemoni();

				if(pokemoni == null) {
					JOptionPane.showMessageDialog(null, "Diemžēl Tev nav pokemonu!"
							+ "\n\n\nSazinies ar direktoru: +371 20000000", 
			    			"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.sp);
					break;
				}
				
				String[] pokMas = new String[pokemoni.size()];
				
				for (int i=0; i<pokemoni.size(); i++) 
					pokMas[i] = pokemoni.get(i).getNos();
				
				String pokemons = (String) JOptionPane.showInputDialog(null, "Izvēlies pokemonu:",
						"Pokemonu akadēmija - pokemonu saraksts", 
						JOptionPane.QUESTION_MESSAGE, null, pokMas, pokMas[0]);
				
				String s = "=====Pokemona informācija=====\n";
				for (int i=0; i<pokemoni.size(); i++) {
					if(pokemoni.get(i).getNos().equals(pokemons)) {
						s += "ID: "+pokemoni.get(i).getID()+
								"\nNosaukums: "+pokemoni.get(i).getNos()+
								"\nTips: "+pokemoni.get(i).getTips()+
								"\nTreneris: "+pokemoni.get(i).getTreneris()+
								"\nLīmenis: "+pokemoni.get(i).getLimenis()+
								"\nSākotnējā enerģija: "+pokemoni.get(i).getSakEnergija()+
								"\nPašreizējā enerģija: "+pokemoni.get(i).getEnergija()+
								"\nEnerģijas patēriņš: "+pokemoni.get(i).getEnergijasP()+
								"\nHP: "+pokemoni.get(i).getHP()+
								"\nXP: "+pokemoni.get(i).getXP()+
								"\n"+"-".repeat(20)+"\nUNIKĀLAIS INFO"+
								"\n"+pokemoni.get(i).unikalsInfo();
					}
				}
				// KATRAM POKEMONAM SAVS GIF
				JOptionPane.showMessageDialog(null, s, "Pokemonu akadēmija - pokemona info", 
						JOptionPane.INFORMATION_MESSAGE);
				break;
			case "Rīkot treniņcīņu" :
				break;
			case "Trenēt pokemonu" :
				break;
			case "Dziedēt pokemonu" :
				break;
			case "Attīstīt pokemonu" :
				break;
			case "Atslēgties" :
				JOptionPane.showMessageDialog(null, "Bye, bye!", 
						"Pokemonu akadēmija - paziņojums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.cryp);
				break;
			}
		} while(!darbiba.equals("Atslēgties"));
		
	}

}
