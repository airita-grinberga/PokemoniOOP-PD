package grinberga;

import javax.swing.JOptionPane;

public class ElektriskaisPokemons extends Pokemons {
	private static final long serialVersionUID = 406224831094698245L;
	
	// Elektriskā pokemona unikālie atribūti
	private int zibensSpeks, parslodzesLimenis, elektribasLadins, hp;
	private double paralizesanasIespeja;
	
	public ElektriskaisPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.zibensSpeks = 35;
		this.paralizesanasIespeja = 0.25;
		this.parslodzesLimenis = 1;
		this.elektribasLadins = 80;
		hp = 80+(limenis*10); // HP aprēķina formula
	}
	
	// Metodes
	public int getZibensSpeks() { return zibensSpeks; }
	public double getParalizesanasIespeja() { return paralizesanasIespeja;}
	public int getParslodzesLimenis() { return parslodzesLimenis; }
	public int getElektribasLadins() { return elektribasLadins;}
	
	public void setElektribasLadins(int elektribasLadins) {
		this.elektribasLadins = elektribasLadins;
	}
	
	// Abstraktās metodes
	@Override
	public int getHP() { return hp; }
	
	@Override
	public int getMaxHP() { return 80+(limenis*10); }
	
	@Override
	public void setHP(int hp) { this.hp=hp; }
	
	@Override
	public String unikalsInfo() {
		return "\nHP: "+hp+
				"\nZibens spēks: "+zibensSpeks+
				"\nParalizēšanas iespēja: "+paralizesanasIespeja+
				"\nPārslodzes līmenis: "+parslodzesLimenis+
				"\nElektrības lādiņs: "+elektribasLadins;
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
			zibensSpeks += 2;
			JOptionPane.showMessageDialog(null, "Spēka treniņš izdevies!"+"\nXP: "+xp+
					"\nEnerģija: "+energija+"\nZibens spēks: "+zibensSpeks, 
		    		"Pokemonu akadēmija - trenēšana", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
			break;
		case "Ātruma" :
			xp += 20;
			energija -= 10;
			elektribasLadins += 20;
			JOptionPane.showMessageDialog(null, "Ātruma treniņš izdevies!"+"\nXP: "+xp+
					"\nEnerģija: "+energija+"\nElektrības lādiņš: "+elektribasLadins, 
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
			zibensSpeks += 10;
			paralizesanasIespeja += 0.05;
			parslodzesLimenis += 5;
			elektribasLadins += 15;
			
		} else if(limenis >= 30 && attistibasLimenis == 2) {
			attistibasLimenis = 3;
			hp += 20;
			energija += 10;
			zibensSpeks += 20;
			paralizesanasIespeja += 0.1;
			parslodzesLimenis += 10;
			elektribasLadins += 30;
		} else 
		    JOptionPane.showMessageDialog(null, nosaukums+" vēl nav gatavs attīstīties!", 
		    		"Pokemonu akadēmija - attīstība", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.sp);
	}

}
