package grinberga;

import javax.swing.JOptionPane;

public class UdensPokemons extends Pokemons {
	private static final long serialVersionUID = 5371335530561536193L;
	
	// Ūdens pokemona unikālie atribūti
	private int udensSpeks, dziedesanasSpeks, aizsardziba, iegremdesanasLimenis, hp; 
		
	public UdensPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.udensSpeks = 30;
		this.dziedesanasSpeks = 20;
		this.aizsardziba = 80;
		this.iegremdesanasLimenis = 1;
		hp = 120+(limenis*10); // HP aprēķina formula
		
	}
	
	// Metodes
	public int getUdensSpeks() { return udensSpeks;}
	public int getDziedesanasSpeks() { return dziedesanasSpeks; }
	public int getAizsardziba() { return aizsardziba; }
	public int getIegremdesanasLimenis() { return iegremdesanasLimenis; }

	// Abstraktās metodes
	@Override
	public int getHP() { return hp; }
	
	@Override
	public int getMaxHP() { return 120+(limenis*10); }
	
	@Override
	public void setHP(int hp) {
		this.hp=hp;
	}
	
	@Override
	public String unikalsInfo() {
		return 	"\nHP: "+hp+
				"\nŪdens spēks: "+udensSpeks+
				"\nDziedēšanas spēks: "+dziedesanasSpeks+
				"\nIegremdēšanas līmenis: "+iegremdesanasLimenis+
				"\nAizsardzība: "+aizsardziba;
	}
	
	@Override
	public void dziedet() {
		if(hp == getMaxHP()) {
		    JOptionPane.showMessageDialog(null,
		        "Pokemons jau ir pilnībā vesels!", "Pokemonu akadēmija - dziedēšana", 
		        JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
		} else {
		    hp = getMaxHP();
		    JOptionPane.showMessageDialog(null,
		        "Pokemons ir pilnībā dziedēts!", "Pokemonu akadēmija - dziedēšana", 
		        JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
		}
	}
	
	@Override
	public void trenet(String trenins) {
		if(energija < 10) {
		    JOptionPane.showMessageDialog(null, "Pokemonam nav pietiekami daudz enerģijas!", "Pokemonu akadēmija - trenēšana", 
		        JOptionPane.WARNING_MESSAGE, PokemonuAkademija.tp);
		    return;
		}
		switch(trenins) {
		case "Spēka" :
			xp += 30;
			energija -= 10;
			udensSpeks += 2;
			JOptionPane.showMessageDialog(null, "Spēka treniņš izdevies!"+"\nXP: "+xp+
					"\nEnerģija: "+energija+"\nŪdens spēks: "+udensSpeks, 
		    		"Pokemonu akadēmija - trenēšana", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
			break;
		case "Ātruma" :
			xp += 20;
			energija -= 10;
			iegremdesanasLimenis += 2;
			JOptionPane.showMessageDialog(null, "Ātruma treniņš izdevies!"+"\nXP: "+xp+
					"\nEnerģija: "+energija+"\nIegremdēšanas līmenis: "+iegremdesanasLimenis, 
		    		"Pokemonu akadēmija - trenēšana", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
			break;
		case "Izturības" :
			xp += 15;
			energija -= 10;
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
		if(limenis >= 15 && attistibasLimenis == 1) {
			attistibasLimenis = 2;
			hp += 20;
			energija += 10;
			udensSpeks += 8;
			dziedesanasSpeks += 12;
			iegremdesanasLimenis += 5;
			aizsardziba += 10;
			
		} else if(limenis >= 30 && attistibasLimenis == 2) {
			attistibasLimenis = 3;
			hp += 20;
			energija += 20;
			udensSpeks += 16;
			dziedesanasSpeks += 24;
			iegremdesanasLimenis += 10;
			aizsardziba += 20;
		} else 
		    JOptionPane.showMessageDialog(null, nosaukums+" vēl nav gatavs attīstīties!", 
		    		"Pokemonu akadēmija - attīstība", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.sp);
	}
}
