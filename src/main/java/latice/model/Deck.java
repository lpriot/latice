package latice.model;

public class Deck {
	
	private int tilesNumber;
	private Tiles tiles[];
	
	public Deck(int tilesNumber, Tiles[] tiles) {
		this.tilesNumber = tilesNumber;
		this.tiles = tiles;
	}

	public Tiles[] getTiles() {
		return tiles;
	}
	

}
