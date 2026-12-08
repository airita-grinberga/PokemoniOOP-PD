package grinberga;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;


public class Direktors {
	static void direktoraPanelis(ArrayList<Treneris> treneruSaraksts, String fNos) {
		String d, v="", u="", l="", p="";
		String[] darbibas = {"Pievienot jaunu treneri", "Treneru saraksts + informācija", "Pievienot jaunu pokemonu (skolēnu)"
				+ "Pokemonu (skolēnu) saraksts", "Atslēgties"};
		Treneris t = null;
		
		do {
			d = (String)(JOptionPane.showInputDialog(null, "Izvēlies darbību", "Darbību izvēle", 
					JOptionPane.QUESTION_MESSAGE, null, darbibas, darbibas[0]));
			if (d.equals(null))
				d = "Atslēgties";
			//PĀRBAUDĪT CANCEL UN KRUSTIŅUS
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
						    
					// PASKAIDROJOŠS KOMENTĀRS
					v = new String(vards.getText());
					u = new String(uzvards.getText());
					l = new String(lvards.getText());
					p = new String(parole.getPassword());
					
						    
					// Lietotājvārda pārbaude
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
							
					// Jauna trenera pievienošana kopējam sarakstam
					t.setVards(v);
					t.setUzvards(u);
					t.setLvards(l);
					t.setParole(p);
					//person.setId(id); RISINĀJUMS ID PIEŠĶIRŠANAI!!!!
					treneruSaraksts.add(t);
					//id++;
					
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
							JOptionPane.QUESTION_MESSAGE, null, treneri, treneri[0]);
					String s = "=====Trenera informācija=====\n";
					int id=0;
					for (int i=0; i<treneruSaraksts.size(); i++) {
						if(treneruSaraksts.get(i).getUzvards().equals(tr)) {
							s += "ID: "+treneruSaraksts.get(i).getId()+
									"\nVārds: "+treneruSaraksts.get(i).getVards()+
									"\nUzvārds: "+treneruSaraksts.get(i).getUzvards()+
									"\nLietotājvārds: "+treneruSaraksts.get(i).getLvards()+
									"\nParole: "+"•".repeat(treneruSaraksts.get(i).getParole().length());
							id = treneruSaraksts.get(i).getId();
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
							if(treneruSaraksts.get(i).getId() == id) {
								treneruSaraksts.remove(i);
								JOptionPane.showMessageDialog(null, "Treneris ar ID: "+id+" ir dzēsts!", 
						    			"Pokemonu akadēmija - paziņojums", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.sp);
							}
				} else 
					JOptionPane.showMessageDialog(null, "Nav reģistrētu treneru!", 
			    			"Pokemonu akadēmija - paziņojums", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.cp);
				break;
			case "Pievienot jaunu pokemonu (skolēnu)" :
				break;
			case "Pokemonu (skolēnu) saraksts" :
				break;
			case "Atslēgties" :
				JOptionPane.showMessageDialog(null, "Bye, bye!", 
						"Pokemonu akadēmija - paziņojums", JOptionPane.WARNING_MESSAGE, PokemonuAkademija.sp);
				break;
			}
		
		} while(!d.equals("Atslēgties"));
		
	}
}
