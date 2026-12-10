package grinberga;

public class LedusPokemons extends Pokemons {
	private static final long serialVersionUID = -8090247212585783927L;
	
	// Ledus pokemona unikālie atribūti
	private int ledusSpeks, aukstumaLimenis, aizsardziba; 
	public double sasaldesanasIespeja;
		
	public LedusPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.ledusSpeks = 30;
		this.sasaldesanasIespeja = 0.25;
		this.aizsardziba = 90;
		this.aukstumaLimenis = 0; // NOMAINĪT
		
	}	
	
	@Override
	public String unikalsInfo() {
		return "\n:Ledus spēks: "+ledusSpeks+
				"\nSasldēšanas iespēja: "+sasaldesanasIespeja+
				"\nAukstuma līmenis: "+aukstumaLimenis+
				"\nAizsardzība: "+aizsardziba;
	}
}
