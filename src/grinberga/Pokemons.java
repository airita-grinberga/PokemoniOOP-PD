package grinberga;

public abstract class Pokemons {
	// Atribūti - visiem pokemoniem kopīgi
	private String nosaukums, tips, treneris;
	private int limenis, hp, energija, xp, id;
	
	// Konstruktors
	protected Pokemons(String nosaukums, String tips, String treneris, 
			int limenis, int hp, int energija, int xp, int id) {
		this.nosaukums = nosaukums;
		this.tips = tips;
		this.treneris = treneris;
		this.limenis = limenis;
		this.hp = 100+(limenis*10); // HP aprēķina formula
		this.energija = energija;
		this.xp = 0;
		this.id = id;
		
	}
	
	// Get metodes
	public String getNos() { return nosaukums; }
	public String getTips() { return tips; }
	public String getTreneris() { return treneris; }
	public int getLimenis() { return limenis; }
	public int getHP() { return hp; }
	public int getEnergija() { return energija; }
	public int getXP() { return xp; }
	public int getID() { return id; }
}
