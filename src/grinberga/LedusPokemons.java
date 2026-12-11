package grinberga;

import javax.swing.JOptionPane;

public class LedusPokemons extends Pokemons {
	private static final long serialVersionUID = -8090247212585783927L;
	
	// Ledus pokemona unikālie atribūti
	private int ledusSpeks, aukstumaLimenis, aizsardziba, hp; 
	public double sasaldesanasIespeja;
	
	public static final int MAX_HP = 1110;
		
	public LedusPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.ledusSpeks = 30;
		this.sasaldesanasIespeja = 0.25;
		this.aizsardziba = 90;
		this.aukstumaLimenis = 0; // NOMAINĪT
		hp = 110+(limenis*10); // HP aprēķina formula
		
	}	
	
	@Override
	public String unikalsInfo() {
		return "\n:Ledus spēks: "+ledusSpeks+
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
}
