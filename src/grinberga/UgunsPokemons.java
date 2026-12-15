package grinberga;

import javax.swing.JOptionPane;

public class UgunsPokemons extends Pokemons {
	private static final long serialVersionUID = 2638328359588842480L;
	
	// Uguns pokemona unikālie atribūti
	private int ugunsSpeks, liesmuIntensitate, karstumaLimenis, hp; 
	private double dedzinasanasIespeja;
	
	public UgunsPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.ugunsSpeks = 45;
		this.dedzinasanasIespeja = 0.2;
		this.liesmuIntensitate = 20;
		this.karstumaLimenis = 2;
		hp = 100+(limenis*10); // HP aprēķina formula
		
	}
	
	// Metodes
	public int getUgunsSpeks() { return ugunsSpeks; }
	public int getLiesmuIntensitate() { return liesmuIntensitate; }
	public int getKarstumaLimenis() { return karstumaLimenis; }
	public double getDedzinasanasIespeja() { return dedzinasanasIespeja; }

	// Abstraktās metodes
	@Override
	public int getHP() { return hp; }
	
	@Override
	public int getMaxHP() { return 100+(limenis*10); }
	
	@Override
	public void setHP(int hp) { this.hp=hp; }

	@Override
	public String unikalsInfo() {
		return 	"\nHP: "+hp+
				"\nUguns spēks: "+ugunsSpeks+
				"\nDedzināšanas iespēja: "+dedzinasanasIespeja+
				"\nKarstuma līmenis: "+karstumaLimenis+
				"\nLiesmu intensitāte: "+liesmuIntensitate;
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
			ugunsSpeks += 2;
			JOptionPane.showMessageDialog(null, "Spēka treniņš izdevies!"+"\nXP: "+xp+
					"\nEnerģija: "+energija+"\nUguns spēks: "+ugunsSpeks, 
		    		"Pokemonu akadēmija - trenēšana", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.hp);
			break;
		case "Ātruma" :
			xp += 20;
			energija -= 10;
			liesmuIntensitate += 2;
			JOptionPane.showMessageDialog(null, "Ātruma treniņš izdevies!"+"\nXP: "+xp+
					"\nEnerģija: "+energija+"\nLiesmu intensitāte: "+liesmuIntensitate, 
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
			ugunsSpeks += 12;
			dedzinasanasIespeja += 0.05;
			karstumaLimenis += 8;
			liesmuIntensitate += 10;
			
		} else if(limenis >= 30 && attistibasLimenis == 2) {
			attistibasLimenis = 3;
			hp += 20;
			energija += 16;
			ugunsSpeks += 24;
			dedzinasanasIespeja += 0.1;
			karstumaLimenis += 16;
			liesmuIntensitate += 20;
		} else 
		    JOptionPane.showMessageDialog(null, nosaukums+" vēl nav gatavs attīstīties!", 
		    		"Pokemonu akadēmija - attīstība", JOptionPane.INFORMATION_MESSAGE, PokemonuAkademija.sp);
	}
}
