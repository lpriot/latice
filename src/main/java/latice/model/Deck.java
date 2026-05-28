package latice.model;

import java.util.ArrayList;

public class Deck {
	
	private int tilesNumber;
	private ArrayList<Tiles> tiles;
	
	public Deck(ArrayList<Tiles> tiles) {
		this.tilesNumber = tiles.size();
		this.tiles = tiles;
	}

	public ArrayList<Tiles> getTiles() {
		return tiles;
	}

	public void setTiles(ArrayList<Tiles> tiles) {
		this.tiles = tiles;
		this.tilesNumber = tiles.size();
	}

	public int getTilesNumber() {
		return tilesNumber;
	}

	public void rmFirstTile() {
		this.tiles.remove(0);
		this.tilesNumber = this.tilesNumber - 1;
	}
	

}
