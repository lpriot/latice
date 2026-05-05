package latice.model;

import java.util.Arrays;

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

	@Override
	public String toString() {
		return "TilesRack [tilesNumber=" + tilesNumber + ", tiles=" + Arrays.toString(tiles) + ", number of tiles remaining in the deck=" + deck.tilesNumber + "]";
	}
	

}
