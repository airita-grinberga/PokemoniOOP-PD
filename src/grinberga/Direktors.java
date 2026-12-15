package grinberga;

import java.awt.*;
import java.util.*;
import javax.swing.*;

public class Direktors {
	static void direktoraPanelis(ArrayList<Treneris> treneruSaraksts, String fNos) {
		String d, v="", u="", l="", p="", tips, nos;
		int id=0;
		String[] darbibas = {"Pievienot jaunu treneri", "Treneru saraksts + informācija", "Pievienot jaunu pokemonu (skolēnu)",
				"Pokemonu (skolēnu) saraksts", "Atslēgties"};
		String[] tipi = {"Elektriskais", "Ūdens", "Ledus", "Uguns"};
		String[] nosaukumi  = new String[3];
		Treneris t = null;
		Pokemons pok = null;
		ArrayList<Pokemons> pokemoni = new ArrayList<Pokemons>();
		
		if(treneruSaraksts.size() != 0)
			id = treneruSaraksts.get(treneruSaraksts.size()-1).getId()+1;
		
		do {
			d = (String)(JOptionPane.showInputDialog(null, "Izvēlies darbību", "Darbību izvēle", 
					JOptionPane.QUESTION_MESSAGE, PokemonuAkademija.cp2, darbibas, darbibas[0]));
			if (d == null)
				d = "Atslēgties";
			
			switch(d) {
			case "Pievienot jaunu treneri" :
				t = new Treneris();
				boolean atrasts, atcelts = false;
				do {
					atrasts = false;
					
					// Lauki trenera informācijas ievadei - vārds, uzvārds, lietotājvārds, parole
					JPanel panel = new JPanel(new BorderLayout(5, 5));
					JPanel label = new JPanel(new GridLayout(0, 1, 2, 2));
					label.add(new JLabel("Vārds:", SwingConstants.RIGHT));
					label.add(new JLabel("Uzvārds:", SwingConstants.RIGHT));
					label.add(new JLabel("Lietotājvārds:", SwingConstants.RIGHT));
					label.add(new JLabel("Parole:", SwingConstants.RIGHT));
					panel.add(label, BorderLayout.WEST);

					JPanel controls = new JPanel(new GridLayout(0, 1, 2, 2));
					JTextField vards = new JTextField();
					controls.add(vards);
					JTextField uzvards = new JTextField();
					controls.add(uzvards);
					JTextField lvards = new JTextField();
					controls.add(lvards);
					JPasswordField parole = new JPasswordField();
					controls.add(parole);
					panel.add(controls, BorderLayout.CENTER);

					int r = JOptionPane.showConfirmDialog(null, panel, "Pokemonu akadēmija - trenera reģistrācija",
							JOptionPane.OK_CANCEL_OPTION);

						if(r != JOptionPane.OK_OPTION) {
							atcelts = true;
						    break;
						}
						    
					// No JTextField un JPassword field iegūst tekstu ar kuru var veikt salīdzināšanu
					v = new String(vards.getText());
					u = new String(uzvards.getText());
					l = new String(lvards.getText());
					p = new String(parole.getPassword());
					
						    
					// Lietotājvārda unikalitātes pārbaude
					for(int i=0; i<treneruSaraksts.size(); i++) 
						if(treneruSaraksts.get(i).getLvards().equals(l))
						   atrasts = true;
						    
					if(atrasts == true) 
						JOptionPane.showMessageDialog(null, "Lietotājvārdam ir jābūt unikālam!", 
								"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.cp);
					
					if(v.length() == 0 || u.length() == 0 || l.length() == 0 || p.length() == 0)
						JOptionPane.showMessageDialog(null, "Nepieciešams aizpildīt visus laukus!", 
								"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.cp);
						    
				} while(atrasts == true || v.length() == 0 || u.length() == 0 || l.length() == 0 || p.length() == 0);
						
				if(atcelts == false) {
					JOptionPane.showMessageDialog(null, "Jauns treneris reģistrēts! 🎉🎉🎉", 
					    	"Pokemonu akadēmija - paziņojums", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
							
					// Trenera objekta informācijas uzstādīšana
					// Jauna trenera pievienošana kopējam sarakstam
					t.setVards(v);
					t.setUzvards(u);
					t.setLvards(l);
					t.setParole(p);
					t.setId(id);
					treneruSaraksts.add(t);
					id++;
					
					Serializacija.Serializet(treneruSaraksts, fNos);
				}
				
				break;
			case "Treneru saraksts + informācija" :
				if(treneruSaraksts.size() != 0) {
					String[] treneri = new String[treneruSaraksts.size()];
					
					for (int i=0; i<treneruSaraksts.size(); i++) 
						treneri[i] = treneruSaraksts.get(i).getUzvards();
					
					String tr = (String) JOptionPane.showInputDialog(null, "Treneru saraksts (izvēlies, lai apskatītu informāciju)",
							"Pokemonu akadēmija - direktors", 
							JOptionPane.QUESTION_MESSAGE, PokemonuAkademija.cp2, treneri, treneri[0]);
					if (tr == null)
						break;
					
					String s = "=====Trenera informācija=====\n";
					int idA=0;
					for (int i=0; i<treneruSaraksts.size(); i++) {
						if(treneruSaraksts.get(i).getUzvards().equals(tr)) {
							s += "ID: "+treneruSaraksts.get(i).getId()+
									"\nVārds: "+treneruSaraksts.get(i).getVards()+
									"\nUzvārds: "+treneruSaraksts.get(i).getUzvards()+
									"\nLietotājvārds: "+treneruSaraksts.get(i).getLvards()+
									"\nParole: "+"•".repeat(treneruSaraksts.get(i).getParole().length());
							idA = treneruSaraksts.get(i).getId();
						}
					}
					
					Object[] options = {"Labi", "Dzēst", "Atcelt"};
					int o = JOptionPane.showOptionDialog(null, s, 
									"Pokemonu akadēmija - trenera info", JOptionPane.DEFAULT_OPTION, 
									JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
					if (o == -1 || o == 2 || o == 0)
						break;
					if (o == 1) // "Dzēst"
						for (int i=0; i<treneruSaraksts.size(); i++) 
							if(treneruSaraksts.get(i).getId() == idA) {
								treneruSaraksts.remove(i);
								JOptionPane.showMessageDialog(null, "Treneris ar ID: "+idA+" ir dzēsts!", 
						    			"Pokemonu akadēmija - paziņojums", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.sp);
								Serializacija.Serializet(treneruSaraksts, fNos);
							}
				} else 
					JOptionPane.showMessageDialog(null, "Nav reģistrētu treneru!", 
			    			"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.cp);
				break;
			case "Pievienot jaunu pokemonu (skolēnu)" :
				boolean pokA = false;
				int idPok=0;
				if(pokemoni.size() != 0)
					idPok = pokemoni.get(pokemoni.size()-1).getID()+1;
				// Jaunu pokemonu var pievienot tikai tad, ja ir reģistrēts vismaz 1 treneris
				if(treneruSaraksts.size() != 0) {
					String[] treneri = new String[treneruSaraksts.size()];
					
					for (int i=0; i<treneruSaraksts.size(); i++) 
						treneri[i] = treneruSaraksts.get(i).getUzvards();
					
					String tr = (String) JOptionPane.showInputDialog(null, "Izvēlies treneri:",
							"Pokemonu akadēmija - pokemona pievienošana", 
							JOptionPane.QUESTION_MESSAGE, PokemonuAkademija.cp2, treneri, treneri[0]);
					if(tr == null)
						break;
					
					for (int i=0; i<treneruSaraksts.size(); i++) {
						if(treneruSaraksts.get(i).getUzvards().equals(tr))
							pokemoni = treneruSaraksts.get(i).getPokemoni();
					}
					
					tips = (String) JOptionPane.showInputDialog(null, "Izvēlies pokemona tipu:",
							"Pokemonu akadēmija - pokemona pievienošana", 
							JOptionPane.QUESTION_MESSAGE, PokemonuAkademija.cp, tipi, tipi[0]);
					if(tips == null)
						break;
					
					// Atkarībā no izvēlētā tipa, tiek pievienoti 3 dažādi nosaukumi, kurus varēs izvēlēties
					switch(tips) {
					case "Elektriskais" :
						nosaukumi[0] = "Pikachu";
						nosaukumi[1] = "Luxray";
						nosaukumi[2] = "Ampharos";
						break;
					case "Ūdens" :
						nosaukumi[0] = "Squirtle";
						nosaukumi[1] = "Gyarados";
						nosaukumi[2] = "Lapras";
						break;
					case "Ledus" :
						nosaukumi[0] = "Snorunt";
						nosaukumi[1] = "Glaceon";
						nosaukumi[2] = "Frosslass";
						break;
					case "Uguns" :
						nosaukumi[0] = "Charmander";
						nosaukumi[1] = "Arcanine";
						nosaukumi[2] = "Ninetales";
						break;
					}
					
					int sk=0;
					do {
						pokA = false;
						nos = (String) JOptionPane.showInputDialog(null, "Izvēlies pokemonu:",
								"Pokemonu akadēmija - pokemona pievienošana", 
								JOptionPane.QUESTION_MESSAGE, PokemonuAkademija.cp, nosaukumi, nosaukumi[0]);
						if (nos == null)
							break;
						
						// Tiek pieņemts, ka ir mēģināts pievienot visus pokemonus
						// Lai tiktu ārā no cikla, izmanto skaitītāju, kurš pēc 3 reizēm pārtrauc pokemona pievienošanu
						if(sk == 3) {
							JOptionPane.showMessageDialog(null, "Izskatās, ka šim trenerim jau ir visi šī tipa pokemoni!", 
					    			"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.cp);
							break;
						}
							
						
						// Pārbaude, vai trenera Pokemonu sarakstā jau nav izvēlētais pokemons, ja ir - prasa vēlreiz
						if(pokemoni != null) {
							for (int i=0; i<pokemoni.size(); i++) {
								if (pokemoni.get(i).getNos().equals(nos))
									pokA = true;
								sk++;
							}
							
							if (pokA == true) 
								JOptionPane.showMessageDialog(null, "Šim trenerim jau ir šāds pokemons!", 
						    			"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.sp);
						}
						
					} while (pokA == true);
					
					if(nos == null || sk == 3)
						break;
			
					Treneris treneris = null;
					for(int i=0; i<treneruSaraksts.size(); i++) {
						if(treneruSaraksts.get(i).getUzvards().equals(tr))
							treneris = treneruSaraksts.get(i);
					}
					
					if (treneris.getPokemoni() == null) {
					    treneris.setPokemoni(new ArrayList<>());
					}
					
					// Pokemona objekta izveide atkarībā no izvēlētā tipa
					if(tips.equals("Elektriskais")) {
						pok = new ElektriskaisPokemons(nos, tips, tr, 1, idPok, 10, 100);
						treneris.getPokemoni().add(pok);
					} else if(tips.equals("Ūdens")) {
						pok = new UdensPokemons(nos, tips, tr, 1, idPok, 4, 80);
						treneris.getPokemoni().add(pok);
					} else if(tips.equals("Uguns")) {
						pok = new UgunsPokemons(nos, tips, tr, 1, idPok, 8, 90);
						treneris.getPokemoni().add(pok);
					} else {
						pok = new LedusPokemons(nos, tips, tr, 1, idPok, 6, 70);
						treneris.getPokemoni().add(pok);
					}
					
					JOptionPane.showMessageDialog(null, "Jauns pokemons pievienots!", 
			    			"Pokemonu akadēmija - paziņojums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.hp);
					Serializacija.Serializet(treneruSaraksts, fNos);
					
				} else
					JOptionPane.showMessageDialog(null, "Ir jābūt reģistrētam vismaz 1 trenerim!", 
			    			"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.cp);
				break;
			case "Pokemonu (skolēnu) saraksts" :
				if(treneruSaraksts.size() != 0) {
					String[] treneri = new String[treneruSaraksts.size()];
					
					for (int i=0; i<treneruSaraksts.size(); i++) 
						treneri[i] = treneruSaraksts.get(i).getUzvards();
					
					String tr = (String) JOptionPane.showInputDialog(null, "Izvēlies treneri:",
							"Pokemonu akadēmija - pokemonu saraksts", 
							JOptionPane.QUESTION_MESSAGE, PokemonuAkademija.cp2, treneri, treneri[0]);
					if(tr == null)
						break;
					
					pokemoni = null;

					for(int i = 0; i < treneruSaraksts.size(); i++) {
					    if(treneruSaraksts.get(i).getUzvards().equals(tr)) {
					        pokemoni = treneruSaraksts.get(i).getPokemoni();
					        break;
					    }
					}
					
					if(pokemoni == null || pokemoni.isEmpty()) {
						JOptionPane.showMessageDialog(null, "Diemžēl šim trenerim nav pokemonu!", 
				    			"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.cp);
						break;
					}
					
					String[] pokMas = new String[pokemoni.size()];
					
					for (int i=0; i<pokemoni.size(); i++) 
						if(pokemoni.get(i).getTreneris().equals(tr))
							pokMas[i] = pokemoni.get(i).getNos();
					
					String pokemons = (String) JOptionPane.showInputDialog(null, "Izvēlies pokemonu:",
							"Pokemonu akadēmija - pokemonu saraksts", 
							JOptionPane.QUESTION_MESSAGE, PokemonuAkademija.cp, pokMas, pokMas[0]);
					if(pokemons == null)
						break;
					
					String s = "=====Pokemona informācija=====\n";
					int idP=0;
					ImageIcon b = null;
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
									"\nAttīstības līmenis: "+pokemoni.get(i).getALimenis()+
									"\nXP: "+pokemoni.get(i).getXP()+
									"\n"+"-".repeat(20)+"\nUNIKĀLAIS INFO"+
									"\n"+pokemoni.get(i).unikalsInfo();
							idP = pokemoni.get(i).getID();
							b = pokemoni.get(i).getBilde();
						}
					}
					
					Object[] options = {"Labi", "Dzēst", "Atcelt"};
					int o = JOptionPane.showOptionDialog(null, s, 
									"Pokemonu akadēmija - pokemona info", JOptionPane.DEFAULT_OPTION, 
									JOptionPane.QUESTION_MESSAGE, b, options, options[0]);
					if (o == -1 || o == 2 || o == 0)
						break;
					if (o == 1) // "Dzēst"
						for (int i=0; i<pokemoni.size(); i++) 
							if(pokemoni.get(i).getID() == idP) {
								pokemoni.remove(i);
								JOptionPane.showMessageDialog(null, "Pokemons ar ID: "+idP+" ir dzēsts!", 
						    			"Pokemonu akadēmija - paziņojums", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.cryp);
							}
				} else
					JOptionPane.showMessageDialog(null, "Ir jābūt reģistrētam vismaz 1 trenerim!", 
			    			"Pokemonu akadēmija - brīdinājums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.cp);
				
				break;
			case "Atslēgties" :
				JOptionPane.showMessageDialog(null, "Bye, bye!", 
						"Pokemonu akadēmija - paziņojums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.cryp);
				break;
			}
		
		} while(!d.equals("Atslēgties"));
		
	}
}
