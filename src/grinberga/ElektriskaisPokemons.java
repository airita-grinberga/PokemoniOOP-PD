package grinberga;

import javax.swing.JOptionPane;

public class ElektriskaisPokemons extends Pokemons {
	private static final long serialVersionUID = 406224831094698245L;
	
	// Elektriskā pokemona unikālie atribūti
	private int zibensSpeks, parslodzesLimenis, elektribasLadins, hp;
	private double paralizesanasIespeja;
	
	public static final int MAX_HP = 1080;
	
	public ElektriskaisPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.zibensSpeks = 35;
		this.paralizesanasIespeja = 0.25;
		this.parslodzesLimenis = 20;//NOMAINĪT
		this.elektribasLadins = 0;
		hp = 80+(limenis*10); // HP aprēķina formula
	}
	
	@Override
	public String unikalsInfo() {
		return "\nZibens spēks: "+zibensSpeks+
				"\nParalizēšanas iespēja: "+paralizesanasIespeja+
				"\nPārslodzes līmenis: "+parslodzesLimenis+
				"\nElektrības lādiņs: "+elektribasLadins;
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
