package grinberga;

public class ElektriskaisPokemons extends Pokemons {
	private static final long serialVersionUID = 406224831094698245L;
	
	// Elektriskā pokemona unikālie atribūti
	private int zibensSpeks, parslodzesLimenis, elektribasLadins;
	private double paralizesanasIespeja;
	
	public ElektriskaisPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.zibensSpeks = 35;
		this.paralizesanasIespeja = 0.25;
		this.parslodzesLimenis = 20;//NOMAINĪT
		this.elektribasLadins = 0;
	}
	
	@Override
	public String unikalsInfo() {
		return "\nZibens spēks: "+zibensSpeks+
				"\nParalizēšanas iespēja: "+paralizesanasIespeja+
				"\nPārslodzes līmenis: "+parslodzesLimenis+
				"\nElektrības lādiņs: "+elektribasLadins;
	}

}
