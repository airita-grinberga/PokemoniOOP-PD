package grinberga;

import javax.swing.JOptionPane;

public class UdensPokemons extends Pokemons {
	private static final long serialVersionUID = 5371335530561536193L;
	
	// Ūdens pokemona unikālie atribūti
	private int udensSpeks, dziedesanasSpeks, aizsardziba, iegremdesanasLimenis, hp; 
	
	public static final int MAX_HP = 1120;
		
	public UdensPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.udensSpeks = 30;
		this.dziedesanasSpeks = 20;
		this.aizsardziba = 80;
		this.iegremdesanasLimenis = 0; // NOMAINĪT
		hp = 120+(limenis*10); // HP aprēķina formula
		
	}
	
	@Override
	public String unikalsInfo() {
		return "\nŪdens spēks: "+udensSpeks+
				"\nDziedēšanas spēks: "+dziedesanasSpeks+
				"\nIegremdēšanas līmenis: "+iegremdesanasLimenis+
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
}
