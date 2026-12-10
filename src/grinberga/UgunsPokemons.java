package grinberga;

public class UgunsPokemons extends Pokemons {
	private static final long serialVersionUID = 2638328359588842480L;
	
	// Uguns pokemona unikālie atribūti
	private int ugunsSpeks, liesmuIntensitate, karstumaLimenis; 
	private double dedzinasanasIespeja;
	
	public UgunsPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.ugunsSpeks = 45;
		this.dedzinasanasIespeja = 0.2;
		this.liesmuIntensitate = 80; // NOMAINĪT
		this.karstumaLimenis = 0; // NOMAINĪT
		
	}

	@Override
	public String unikalsInfo() {
		return "\nUguns spēks: "+ugunsSpeks+
				"\nDedzināšanas iespēja: "+dedzinasanasIespeja+
				"\nKarstuma līmenis: "+karstumaLimenis+
				"\nLiesmu intensitāte: "+liesmuIntensitate;
	}
}
