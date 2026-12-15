package grinberga;

import javax.swing.JOptionPane;

public class LedusPokemons extends Pokemons {
	private static final long serialVersionUID = -8090247212585783927L;
	
	// Ledus pokemona unikālie atribūti
	private int ledusSpeks, aukstumaLimenis, aizsardziba, hp, MAX_HP = 1110; 
	public double sasaldesanasIespeja;
		
	public LedusPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.ledusSpeks = 30;
		this.sasaldesanasIespeja = 0.25;
		this.aizsardziba = 90;
		this.aukstumaLimenis = 0; // NOMAINĪT
		hp = 110+(limenis*10); // HP aprēķina formula
		
	}	
	
	// Metodes
	public int getLedusSpeks() { return ledusSpeks; }
	public int getAukstumaLimenis() { return aukstumaLimenis; }
	public int getAizsardziba() { return aizsardziba; }
	public double getSasaldesanasIespeja() { return sasaldesanasIespeja; }

	// Abstraktās metodes
	@Override
	public int getHP() { return hp; }
	
	@Override
	public int getMaxHP() { return MAX_HP; }
	
	@Override
	public void setHP(int hp) { this.hp=hp; }
	
	@Override
	public String unikalsInfo() {
		return 	"\nHP: "+hp+
				"\n:Ledus spēks: "+ledusSpeks+
				"\nSasldēšanas iespēja: "+sasaldesanasIespeja+
				"\nAukstuma līmenis: "+aukstumaLimenis+
				"\nAizsardzība: "+aizsardziba;
	}
	
	@Override
	public void dziedet() {
		if(hp == MAX_HP) {
			// KATRA POKEMONA GIF
		    JOptionPane.showMessageDialog(null,
		        "Pokemons jau ir pilnībā vesels!", "Pokemonu akadēmija - dziedēšana", 
		        JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
		} else {
		    hp = MAX_HP;
		    JOptionPane.showMessageDialog(null,
		        "Pokemons ir pilnībā dziedēts!", "Pokemonu akadēmija - dziedēšana", 
		        JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
		}
	}
	
	@Override
	public void trenet(String trenins) {
		// tiredPikachu.gif
		if(energija < 10) {
		    JOptionPane.showMessageDialog(null, "Pokemonam nav pietiekami daudz enerģijas!", "Pokemonu akadēmija - trenēšana", 
		        JOptionPane.WARNING_MESSAGE);
		    return;
		}
		switch(trenins) {
		case "Spēka" :
			xp += 30;
			energija -= 15;
			ledusSpeks += 2;
			JOptionPane.showMessageDialog(null, "Spēka treniņš izdevies!"+"\nXP: "+xp+
					"\nEnerģija: "+energija+"\nLedus spēks: "+ledusSpeks, 
		    		"Pokemonu akadēmija - trenēšana", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
			break;
		case "Ātruma" :
			xp += 20;
			energija -= 10;
			sasaldesanasIespeja += 0.02;
			JOptionPane.showMessageDialog(null, "Ātruma treniņš izdevies!"+"\nXP: "+xp+
					"\nEnerģija: "+energija+"\nSasaldēšanas iespēja: "+sasaldesanasIespeja, 
		    		"Pokemonu akadēmija - trenēšana", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
			break;
		case "Izturības" :
			xp += 15;
			energija -= 5;
			hp += 5;
			JOptionPane.showMessageDialog(null, "Izturības treniņš izdevies!"+"\nXP: "+xp+
					"\nEnerģija: "+energija+"\nHP: "+hp, 
		    		"Pokemonu akadēmija - trenēšana", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
			break;
		}
		
		if(limenis == 100) {
			JOptionPane.showMessageDialog(null, nosaukums+" ir sasniedzis maksimālo līmeni!", 
		    		"Pokemonu akadēmija - trenēšana", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
			return;
		}
		
		if(xp >= limenis * 50) {
		    limenis++;
		    xp = 0;
		    JOptionPane.showMessageDialog(null, "Yayy!! "+nosaukums+" izdevās sasniegt "+limenis+". līmeni!", 
		    		"Pokemonu akadēmija - trenēšana", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
		}
		else
			//PIELIKT CIK XP PIETRŪKST
			 JOptionPane.showMessageDialog(null, "Diemžēl "+nosaukums+" pietrūkst XP, lai palielinātu līmeni!", 
			    		"Pokemonu akadēmija - trenēšana", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.sp);
	}
	
	@Override
	public void attistit() {
		if(limenis == 15 && attistibasLimenis == 1) {
			attistibasLimenis = 2;
			hp += 20;
			energija += 10;
			ledusSpeks += 10;
			sasaldesanasIespeja += 0.05;
			aukstumaLimenis += 5;
			aizsardziba += 10;
			
		} else if(limenis == 30 && attistibasLimenis == 2) {
			attistibasLimenis = 3;
			hp += 20;
			energija += 10;
			ledusSpeks += 20;
			sasaldesanasIespeja += 0.1;
			aukstumaLimenis += 10;
			aizsardziba += 20;
		} else 
		    JOptionPane.showMessageDialog(null, nosaukums+" vēl nav gatavs attīstīties!", 
		    		"Pokemonu akadēmija - attīstība", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.sp);
	}
}
