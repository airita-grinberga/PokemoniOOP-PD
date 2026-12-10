package grinberga;

import javax.swing.JOptionPane;

public class TreneraPanelis {
	static void izvele(Treneris treneris) {
		String darbiba;
		String[] darbibas = {"Apsaktīt savus pokemonus (skolēnus)", "Rīkot treniņcīņu", "Trenēt pokemonu",
				"Dziedēt pokemonu", "Attīstīt pokemonu", "Atslēgties"};
		do {
			darbiba = (String) JOptionPane.showInputDialog(null, "Izvēlies darbību:",
					"Pokemonu akadēmija - trenera panelis", 
					JOptionPane.QUESTION_MESSAGE, null, darbibas, darbibas[0]);
			if (darbiba == null)
				darbiba = "Atslēgties";
			
			switch(darbiba) {
			case "Apsaktīt savus pokemonus (skolēnus)" :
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
