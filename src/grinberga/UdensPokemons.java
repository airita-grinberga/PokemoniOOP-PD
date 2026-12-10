package grinberga;

public class UdensPokemons extends Pokemons {
	private static final long serialVersionUID = 5371335530561536193L;
	
	// Ūdens pokemona unikālie atribūti
	private int udensSpeks, dziedesanasSpeks, aizsardziba, iegremdesanasLimenis; 
		
	public UdensPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.udensSpeks = 30;
		this.dziedesanasSpeks = 20;
		this.aizsardziba = 80;
		this.iegremdesanasLimenis = 0; // NOMAINĪT
		
	}
	
	@Override
	public String unikalsInfo() {
		return "\nŪdens spēks: "+udensSpeks+
				"\nDziedēšanas spēks: "+dziedesanasSpeks+
				"\nIegremdēšanas līmenis: "+iegremdesanasLimenis+
				"\nAizsardzība: "+aizsardziba;
	}
}
