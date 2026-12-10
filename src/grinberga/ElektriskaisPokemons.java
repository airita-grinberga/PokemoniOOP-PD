package grinberga;

public class ElektriskaisPokemons extends Pokemons {
	private int zibensSpeks, parslodzesLimenis, elektribasLadins;
	private double paralizesanasIespeja;
	
	public ElektriskaisPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.zibensSpeks = 35;
		this.paralizesanasIespeja = 0.25;
		this.parslodzesLimenis = 20;//nomainīt vērtību
		this.elektribasLadins = 0;
	}

}
