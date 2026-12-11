package grinberga;

import javax.swing.JOptionPane;

public class UgunsPokemons extends Pokemons {
	private static final long serialVersionUID = 2638328359588842480L;
	
	// Uguns pokemona unikālie atribūti
	private int ugunsSpeks, liesmuIntensitate, karstumaLimenis, hp; 
	private double dedzinasanasIespeja;
	
	public static final int MAX_HP = 1100;
	
	public UgunsPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.ugunsSpeks = 45;
		this.dedzinasanasIespeja = 0.2;
		this.liesmuIntensitate = 80; // NOMAINĪT
		this.karstumaLimenis = 0; // NOMAINĪT
		hp = 100+(limenis*10); // HP aprēķina formula
		
	}

	@Override
	public String unikalsInfo() {
		return "\nUguns spēks: "+ugunsSpeks+
				"\nDedzināšanas iespēja: "+dedzinasanasIespeja+
				"\nKarstuma līmenis: "+karstumaLimenis+
				"\nLiesmu intensitāte: "+liesmuIntensitate;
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
}
