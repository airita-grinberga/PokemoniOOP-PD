package grinberga;

public class LedusPokemons extends Pokemons {
	private int ledusSpeks, aukstumaLimenis, aizsardziba; 
	public double sasaldesanasIespeja;
		
	public LedusPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.ledusSpeks = 30;
		this.sasaldesanasIespeja = 0.25;
		this.aizsardziba = 90;
		this.aukstumaLimenis = 0; // nomainīt vērtību
		
	}	
}
