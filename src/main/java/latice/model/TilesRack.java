package latice.model;

public class TilesRack {
	
	private int tilesNumber;
	private Tiles tiles[];
	private Deck deck;
	
	public TilesRack(int tilesNumber, Tiles[] tiles, Deck deck) {
		this.tilesNumber = tilesNumber;
		this.tiles = tiles;
		this.deck = deck;
	}

	public Tiles[] getTiles() {
		return this.tiles;
	}

	public void setTiles(Tiles[] tiles) {
		this.tiles = tiles;
	}
	

}
