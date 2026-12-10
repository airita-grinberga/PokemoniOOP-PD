package grinberga;

public class UgunsPokemons extends Pokemons {
	private int ugunsSpeks, liesmuIntensitate, katstumaLimenis; 
	private double dedzinasanasIespeja;
	
	public UgunsPokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		super(nosaukums, tips, treneris, limenis, id, energijasPaterins, sakumaEnergija);
		this.ugunsSpeks = 45;
		this.dedzinasanasIespeja = 0.2;
		this.liesmuIntensitate = 80; // nomainīt vērtību
		this.katstumaLimenis = 0; // nomainīt vērtību
		
	}
}
