package grinberga;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class TreneraPanelis {
	static Pokemons pokemonaIzvele(ArrayList<Pokemons> pokemoni, Treneris treneris) {
		String pokemons;
		Pokemons pok = null;
		pokemoni = null;
		pokemoni = treneris.getPokemoni();

		if(pokemoni.size() == 0) {
			JOptionPane.showMessageDialog(null, "Diemžēl Tev nav pokemonu!"
					+ "\n\n\nSazinies ar direktoru: +371 20000000", 
	    			"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.sp);
			return null;
		}
		
		 String[] pokMas = new String[pokemoni.size()];
		
		for (int i=0; i<pokemoni.size(); i++) 
			pokMas[i] = pokemoni.get(i).getNos();
		
		pokemons = (String) JOptionPane.showInputDialog(null, "Izvēlies pokemonu:",
				"Pokemonu akadēmija - izvēle", 
				JOptionPane.QUESTION_MESSAGE, PokemonuAkademija.cp, pokMas, pokMas[0]);
		if (pokemons == null)
			return null;
		
		for (int i=0; i<pokemoni.size(); i++) {
			if(pokemoni.get(i).getNos().equals(pokemons))
				pok = pokemoni.get(i);
		}
		return pok;
	}
	
	static void izvele(Treneris treneris) {
		String darbiba;
		String[] darbibas = {"Apsaktīt savus pokemonus (skolēnus)", "Rīkot treniņcīņu", "Trenēt pokemonu",
				"Dziedēt pokemonu", "Attīstīt pokemonu", "Atslēgties"};
		ArrayList<Pokemons> pokemoni = new ArrayList<Pokemons>();
		
		do {
			darbiba = (String) JOptionPane.showInputDialog(null, "Izvēlies darbību:",
					"Pokemonu akadēmija - trenera panelis", 
					JOptionPane.QUESTION_MESSAGE, PokemonuAkademija.cp2, darbibas, darbibas[0]);
			if (darbiba == null)
				darbiba = "Atslēgties";
			
			switch(darbiba) {
			case "Apsaktīt savus pokemonus (skolēnus)" :
				Pokemons pok = pokemonaIzvele(pokemoni, treneris);
				String s = "";
				if(pok != null)
					s = "=====Pokemona informācija=====\n"+
						"ID: "+pok.getID()+
						"\nNosaukums: "+pok.getNos()+
						"\nTips: "+pok.getTips()+
						"\nTreneris: "+pok.getTreneris()+
						"\nLīmenis: "+pok.getLimenis()+
						"\nSākotnējā enerģija: "+pok.getSakEnergija()+
						"\nPašreizējā enerģija: "+pok.getEnergija()+
						"\nEnerģijas patēriņš: "+pok.getEnergijasP()+
						"\nAttīstības līmenis: "+pok.getALimenis()+
						"\nXP: "+pok.getXP()+
						"\n"+"-".repeat(20)+"\nUNIKĀLAIS INFO"+
						"\n"+pok.unikalsInfo();
						
				JOptionPane.showMessageDialog(null, s, "Pokemonu akadēmija - pokemona info", 
						JOptionPane.INFORMATION_MESSAGE, pok.getBilde());
				break;
			case "Rīkot treniņcīņu" :
				ArrayList<Pokemons> cinasPokemoni = treneris.getPokemoni();
			    if (cinasPokemoni == null || cinasPokemoni.size() < 2) {
			        JOptionPane.showMessageDialog(null, "Treniņcīņai nepieciešami vismaz 2 pokemoni!", 
			        		"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.cp);
			        break;
			    }
			    Pokemons pok1 = pokemonaIzvele(cinasPokemoni, treneris);
			    if (pok1 == null) break;
			    Pokemons pok2 = pokemonaIzvele(cinasPokemoni, treneris);
			    if (pok2 == null) break;
			    if (pok1 == pok2) {
			        JOptionPane.showMessageDialog(null, "Pokemons nevar cīnīties pats pret sevi!",
			        		"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.cp);
			        break;
			    }
			    new TrenincinuPanelis(pok1, pok2);
			    break;
			case "Trenēt pokemonu" :
				pok = pokemonaIzvele(pokemoni, treneris);
				if(pok != null) {
					String[] trenini = {"Spēka", "Ātruma", "Izturības"};
					String trenins = (String) JOptionPane.showInputDialog(null, "Izvēlies treniņa veidu:",
							"Pokemonu akadēmija - trenēšana", 
							JOptionPane.QUESTION_MESSAGE, PokemonuAkademija.ep, trenini, trenini[0]);
					if(trenins == null)
						break;
					pok.trenet(trenins);
				}
				break;
			case "Dziedēt pokemonu" :
				pok = pokemonaIzvele(pokemoni, treneris);
				if(pok != null)
					pok.dziedet();
				break;
			case "Attīstīt pokemonu" :
				pok = pokemonaIzvele(pokemoni, treneris);
				if(pok != null)
					pok.attistit();
				break;
			case "Atslēgties" :
				JOptionPane.showMessageDialog(null, "Bye, bye!", 
						"Pokemonu akadēmija - paziņojums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.cryp);
				break;
			}
		} while(!darbiba.equals("Atslēgties"));
	}
}